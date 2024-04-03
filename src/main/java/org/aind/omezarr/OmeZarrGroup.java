package org.aind.omezarr;

import org.aind.omezarr.zarr.ExternalZarrStore;

import java.nio.file.Path;

public interface OmeZarrGroup {
    Path getRootPath();

    ExternalZarrStore getStore();

    int getDatasetCount();

    int getDatasetCount(int multiscaleIdx);

    OmeZarrDatasetBase getDataset(int datasetIdx);

    OmeZarrDatasetBase getDataset(int multiscaleIdx, int datasetIdx);
}
