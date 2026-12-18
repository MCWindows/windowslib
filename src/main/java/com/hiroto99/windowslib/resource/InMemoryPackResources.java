package com.hiroto99.windowslib.resource;

import net.minecraft.SharedConstants;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.server.packs.resources.IoSupplier;
import org.jetbrains.annotations.Nullable;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.*;

public class InMemoryPackResources implements PackResources {
    private final PackLocationInfo locationInfo;
    private final Map<Identifier, byte[]> resources = new HashMap<>();
    private final Set<String> namespaces = new HashSet<>();

    public InMemoryPackResources(PackLocationInfo locationInfo) {
        this.locationInfo = locationInfo;
    }

    // メモリ上にリソース（PNGバイト列やJSON文字列のバイト列）を追加するメソッド
    public void putResource(Identifier id, byte[] data) {
        this.resources.put(id, data);
        this.namespaces.add(id.getNamespace());
    }

    @Nullable
    @Override
    public IoSupplier<InputStream> getRootResource(String... elements) {
        return null;
    }

    @Nullable
    @Override
    public IoSupplier<InputStream> getResource(PackType type, Identifier location) {
        if (type != PackType.CLIENT_RESOURCES) return null;
        byte[] data = resources.get(location);
        return data != null ? () -> new ByteArrayInputStream(data) : null;
    }

    @Override
    public void listResources(PackType type, String namespace, String path, ResourceOutput output) {
        if (type != PackType.CLIENT_RESOURCES) return;
        for (Map.Entry<Identifier, byte[]> entry : resources.entrySet()) {
            Identifier id = entry.getKey();
            if (id.getNamespace().equals(namespace) && id.getPath().startsWith(path)) {
                byte[] data = entry.getValue();
                output.accept(id, () -> new ByteArrayInputStream(data));
            }
        }
    }

    @Override
    public Set<String> getNamespaces(PackType type) {
        return type == PackType.CLIENT_RESOURCES ? namespaces : Collections.emptySet();
    }

    @Nullable
    @Override
    @SuppressWarnings("unchecked")
    public <T> T getMetadataSection(MetadataSectionType<T> deserializer) {
        if (deserializer == PackMetadataSection.CLIENT_TYPE) {
            // 現在のゲームバージョンに適合するメタデータを自動生成して返す
            PackMetadataSection meta = new PackMetadataSection(
                    Component.literal("Dynamic Resources"),
                    SharedConstants.getCurrentVersion().packVersion(PackType.CLIENT_RESOURCES).minorRange()
            );
            return (T) meta;
        }
        return null;
    }

    @Override
    public PackLocationInfo location() {
        return this.locationInfo;
    }

    @Override
    public void close() {
        // メモリ上のデータのみのため解放処理は不要
    }
}
