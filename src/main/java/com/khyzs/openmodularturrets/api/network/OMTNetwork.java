package com.khyzs.openmodularturrets.api.network;

import com.khyzs.openmodularturrets.api.turret.IBaseController;
import com.khyzs.openmodularturrets.handler.OMTNetworkManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class OMTNetwork {
    private final Map<BlockPos, INetworkTile> devices = new ConcurrentHashMap<>();
    private final Level level;
    private final UUID uuid;
    private String name;

    public OMTNetwork(Level level) {
        this.level = level;
        this.uuid = UUID.randomUUID();
        OMTNetworkManager.getInstance().registerNetwork(this);
    }

    public OMTNetwork(Level level, String name) {
        this.level = level;
        this.uuid = UUID.randomUUID();
        this.name = name;
        OMTNetworkManager.getInstance().registerNetwork(this);
    }

    public OMTNetwork(Level level, String name, UUID uuid) {
        this.level = level;
        this.uuid = uuid;
        this.name = name;
        OMTNetworkManager.getInstance().registerNetwork(this);
        this.loadFromDisk(uuid, level);
    }

    //每tick收集能量需求并分配
    public void tick() {
        List<IPowerExchangeTile> delivering = new ArrayList<>();
        List<IPowerExchangeTile> requiring = new ArrayList<>();
        int powerRequired = 0, powerToDeliver = 0;

        for (Map.Entry<BlockPos, INetworkTile> device : devices.entrySet()) {
            if (level.isLoaded(device.getKey()) && device.getValue() instanceof IPowerExchangeTile) {
                IPowerExchangeTile pe = (IPowerExchangeTile) device.getValue();
                if (pe.deliversEnergy()) {
                    delivering.add(pe);
                } else if (pe.requiresEnergy()) {
                    requiring.add(pe);
                }
            }
        }

        for (IPowerExchangeTile tile : requiring) {
            powerRequired += Math.min(tile.getEnergyStorage().getMaxReceive(),
                    tile.getEnergyStorage().getMaxEnergyStored() - tile.getEnergyStorage().getEnergyStored());
        }
        for (IPowerExchangeTile tile : delivering) {
            powerToDeliver += Math.min(powerRequired - powerToDeliver, Math.min(tile.getEnergyStorage().getMaxExtract(),
                    tile.getEnergyStorage().getEnergyStored()));
        }
        if (!requiring.isEmpty() && powerToDeliver > 0) {
            int perDevice = powerToDeliver / requiring.size();
            for (IPowerExchangeTile tile : requiring) {
                tile.getEnergyStorage().receiveEnergy(perDevice, false);
                powerToDeliver -= perDevice;
            }
        }
    }

    @Nullable
    public IBaseController getController() {
        for (INetworkTile device : devices.values()) {
            if (device instanceof IBaseController) {
                return (IBaseController) device;
            }
        }
        return null;
    }

    public boolean addDevice(INetworkTile tile) {
        boolean controllerExists = getController() != null;
        if (tile instanceof IBaseController && !controllerExists) {
            this.devices.putIfAbsent(tile.getPosition(), tile);
            return true;
        } else if (!(tile instanceof IBaseController)) {
            this.devices.putIfAbsent(tile.getPosition(), tile);
            return true;
        }
        return false;
    }

    public boolean removeDevice(INetworkTile tile) {
        return this.devices.remove(tile.getPosition()) != null;
    }

    @Nullable
    public INetworkTile getConnectedDevice(BlockPos pos) {
        return level.isLoaded(pos) ? devices.get(pos) : null;
    }

    public Collection<INetworkTile> getAllDevices() {
        return devices.values();
    }

    public Level getLevel() {
        return level;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private boolean isSplitted() {
        if (devices.isEmpty()) return true;
        HashMap<BlockPos, INetworkTile> tempmap = new HashMap<>();
        BlockPos start = (BlockPos) devices.keySet().toArray()[0];
        recursiveSearch(start, null, tempmap);
        return tempmap.keySet().equals(devices.keySet());
    }

    private void recursiveSearch(BlockPos pos, @Nullable Direction from, HashMap<BlockPos, INetworkTile> tempmap) {
        for (Direction facing : Direction.values()) {
            BlockEntity te = level.getBlockEntity(pos.relative(facing));
            if (!facing.equals(from) && te instanceof INetworkTile) {
                tempmap.put(pos.relative(facing), (INetworkTile) te);
                recursiveSearch(pos.relative(facing), facing.getOpposite(), tempmap);
            }
        }
    }

    public void splitNetwork() {
        if (!isSplitted()) {
            for (INetworkTile tile : devices.values()) {
                tile.setNetwork(null);
            }
        }
    }

    public void mergeNetwork(OMTNetwork network) {
        for (INetworkTile tile : network.getAllDevices()) {
            devices.putIfAbsent(tile.getPosition(), tile);
            tile.setNetwork(this);
        }
        network.destroy();
    }

    public CompoundTag getAsNBTTagCompound() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("uuid", this.uuid);
        if (this.name != null) {
            tag.putString("name", this.name);
        }
        return tag;
    }

    private void destroy() {
        OMTNetworkManager.getInstance().removeNetwork(this);
        this.devices.clear();
    }

    // 磁盘持久化
    public void saveToDisk() {
        if (!(level instanceof ServerLevel serverLevel)) return;
        Path saveRoot = serverLevel.getServer().getWorldPath(net.minecraft.world.level.storage.LevelResource.ROOT);
        Path path = Paths.get(saveRoot.toString(), "omt");
        Path fullpath = Paths.get(saveRoot.toString(), "omt", "network-" + this.getUuid() + ".sav");
        try {
            if (Files.notExists(path)) {
                Files.createDirectories(path);
            }
            try (FileOutputStream saveFile = new FileOutputStream(fullpath.toFile());
                 ObjectOutputStream save = new ObjectOutputStream(saveFile)) {
                save.writeObject(new HashSet<>(this.devices.keySet()));
            }
        } catch (Exception e) {
            e.printStackTrace();
            try {
                Files.deleteIfExists(fullpath);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFromDisk(UUID uuid, Level level) {
        if (!(level instanceof ServerLevel serverLevel)) return;
        try {
            Path saveRoot = serverLevel.getServer().getWorldPath(net.minecraft.world.level.storage.LevelResource.ROOT);
            Path fullpath = Paths.get(saveRoot.toString(), "omt", "network-" + uuid + ".sav");
            if (!Files.exists(fullpath)) return;
            Set<BlockPos> tempList;
            try (FileInputStream saveFile = new FileInputStream(fullpath.toFile());
                 ObjectInputStream save = new ObjectInputStream(saveFile)) {
                Object object = save.readObject();
                tempList = (HashSet<BlockPos>) object;
            }
            for (BlockPos pos : tempList) {
                BlockEntity te = level.getBlockEntity(pos);
                if (te instanceof INetworkTile netTile) {
                    devices.put(pos, netTile);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
