package org.aind.omezarr;

import ucar.ma2.InvalidRangeException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OmeZarrDistributedDataset extends OmeZarrDatasetBase {

    private List<OmeZarrDataset> datasets = new ArrayList<>();

    public OmeZarrDistributedDataset(List<OmeZarrDataset> datasets) {
        if (datasets != null) {
            this.datasets = datasets;
        }
    }

    @Override
    public ArrayList<OmeZarrCoordinateTransformation> getCoordinateTransformations() {
        if (datasets.isEmpty()) {
            return null;
        }

        return datasets.get(0).getCoordinateTransformations();
    }

    public OmeZarrMultiscale getMultiscale() {
        if (datasets.isEmpty()) {
            return null;
        }

        return datasets.get(0).getMultiscale();
    }

    @Override
    public OmeZarrIndexGenerator getIndexGenerator() {
        if (datasets.isEmpty()) {
            return null;
        }

        return datasets.get(0).getIndexGenerator();
    }

    @Override
    public int[] getRawShape() {
        if (datasets.isEmpty()) {
            return null;
        }

        int[] shape = datasets.get(0).getRawShape();

        shape[1] = datasets.size();

        return shape;
    }

    @Override
    public int[] getRawChunks() {
        if (datasets.isEmpty()) {
            return null;
        }

        return datasets.get(0).getRawChunks();
    }

    @Override
    public OmeZarrPoint getSpatialOrigin(OmeZarrAxisUnit unitType) {
        if (datasets.isEmpty()) {
            return null;
        }

        return datasets.get(0).getSpatialOrigin(unitType);
    }

    @Override
    public OmeZarrPoint getSpatialExtents(OmeZarrAxisUnit unitType) {
        if (datasets.isEmpty()) {
            return null;
        }

        return datasets.get(0).getSpatialExtents(unitType);
    }

    @Override
    public OmeZarrValue getSpatialResolution(OmeZarrAxisUnit unitType) {
        if (datasets.isEmpty()) {
            return null;
        }

        return datasets.get(0).getSpatialResolution(unitType);
    }

    @Override
    public OmeZarrReadChunk readChunkForLocation(OmeZarrValue location) {
        if (datasets.isEmpty()) {
            return null;
        }

        return datasets.get(0).readChunkForLocation(location);
    }

    @Override
    public boolean getIsUnsigned() throws IOException {
        if (datasets.isEmpty()) {
            return false;
        }

        return datasets.get(0).getIsUnsigned();
    }

    @Override
    public double getMinSpatialResolution() {
        if (datasets.isEmpty()) {
            return 0;
        }

        return datasets.get(0).getMinSpatialResolution();
    }

    @Override
    public boolean isValid() {
        if (datasets.isEmpty()) {
            return false;
        }

        return datasets.get(0).isValid();
    }

    @Override
    public short[] readShort() throws IOException, InvalidRangeException {
        if (datasets.isEmpty()) {
            return null;
        }

        return datasets.get(0).readShort();
    }

    @Override
    public short[] readShort(int timeIndex, int channelIndex, int zIndex) throws IOException, InvalidRangeException {
        if (datasets.isEmpty()) {
            return null;
        }

        return datasets.get(channelIndex).readShort(timeIndex, 0, zIndex);
    }

    @Override
    public byte[] readByte(int[] shape, int[] fromPosition) throws IOException, InvalidRangeException {
        if (datasets.isEmpty()) {
            return null;
        }

        int[] modPosition = new int[fromPosition.length];

        System.arraycopy(fromPosition, 0, modPosition, 0, fromPosition.length);

        int channelIndex = fromPosition[1];

        modPosition[1] = 0;

        return datasets.get(channelIndex).readByte(shape, modPosition);
    }

    @Override
    public short[] readShort(int[] shape, int[] fromPosition) throws IOException, InvalidRangeException {
        if (datasets.isEmpty()) {
            return null;
        }

        int[] modPosition = new int[fromPosition.length];

        System.arraycopy(fromPosition, 0, modPosition, 0, fromPosition.length);

        int channelIndex = fromPosition[1];

        modPosition[1] = 0;

        return datasets.get(channelIndex).readShort(shape, modPosition);
    }

    @Override
    public short[] readShortAsParallel(int[] shape, int[] fromPosition, int numTasks) throws IOException {
        if (datasets.isEmpty()) {
            return null;
        }

        int[] modPosition = new int[fromPosition.length];

        System.arraycopy(fromPosition, 0, modPosition, 0, fromPosition.length);

        int channelIndex = fromPosition[1];

        modPosition[1] = 0;

        return datasets.get(channelIndex).readShortAsParallel(shape, modPosition, numTasks);
    }
}
