package org.aind.omezarr;

import org.aind.omezarr.zarr.ExternalZarrStore;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class OmeZarrDistributedGroup implements OmeZarrGroup {

    private final Path rootPath;

    private final ExternalZarrStore externalZarrStore;

    private List<OmeZarrGroup> channelGroups = new ArrayList<>();

    protected OmeZarrDistributedGroup(Path rootPath) {
        this.rootPath = rootPath;

        this.externalZarrStore = null;
    }

    protected OmeZarrDistributedGroup(ExternalZarrStore externalZarrStore) {
        this.rootPath = null;

        this.externalZarrStore = externalZarrStore;
    }

    @Override
    public Path getRootPath() {
        return rootPath;
    }

    @Override
    public ExternalZarrStore getStore() {
        return externalZarrStore;
    }

    @Override
    public int getDatasetCount() {
        return getDatasetCount(0);
    }

    @Override
    public int getDatasetCount(int multiscaleIdx) {
        if (channelGroups.isEmpty()) {
            return 0;
        }

        return channelGroups.get(0).getDatasetCount();
    }

    @Override
    public OmeZarrDatasetBase getDataset(int datasetIdx) {
        return getDataset(0, datasetIdx);
    }

    @Override
    public OmeZarrDatasetBase getDataset(int multiscaleIdx, int datasetIdx) {
        List<OmeZarrDataset> datasets = new ArrayList<>();

        for (OmeZarrGroup group : channelGroups) {
            datasets.add(group.getDataset(multiscaleIdx, datasetIdx));
        }

        return new OmeZarrDistributedDataset(datasets);
    }

    protected OmeZarrGroup readAttributes() {
        try {
            if (rootPath != null) {
                channelGroups = Files.walk(Paths.get(rootPath.toString()), 1)
                        .filter(Files::isDirectory)
                        .filter(f -> !f.equals(rootPath))
                        .map(Path::toString)
                        .filter(s -> s.endsWith(".zarr"))
                        .map(OmeZarrGroupFactory::open)
                        .filter(g -> g instanceof OmeZarrDefaultGroup)
                        .collect(Collectors.toList());
            } else if (externalZarrStore != null) {
                channelGroups = Arrays.stream(externalZarrStore.list(""))
                        .map(s -> externalZarrStore.getPrefix() + s)
                        .map(externalZarrStore::cloneWithPrefix)
                        .map(OmeZarrGroupFactory::open)
                        .filter(g -> g instanceof OmeZarrDefaultGroup)
                        .collect(Collectors.toList());
            }
        } catch (IOException ignored) {
        }

        // TODO validate consistency across OmeZarrGroups for each channel.

        return this;
    }
}
