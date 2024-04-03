package org.aind.omezarr.zarr;

import com.bc.zarr.storage.Store;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.TreeSet;
import java.util.stream.Stream;

public class ExternalZarrStore implements Store {

    protected final String prefix;

    public ExternalZarrStore(String prefix) {
        this.prefix = prefix;
    }

    public String getPrefix() {
        return prefix;
    }

    public ExternalZarrStore cloneWithPrefix(String prefix) {
        return new ExternalZarrStore(prefix);
    }

    public boolean exists(String s) {
        return false;
    }

    public String[] list(final String pathName) {
        return new String[0];
    }

    @Override
    public InputStream getInputStream(String s) {
        return null;
    }

    @Override
    public OutputStream getOutputStream(String s) {
        return null;
    }

    @Override
    public void delete(String s) {
    }

    @Override
    public TreeSet<String> getArrayKeys() {
        return null;
    }

    @Override
    public TreeSet<String> getGroupKeys() {
        return null;
    }

    @Override
    public TreeSet<String> getKeysEndingWith(String s) {
        return null;
    }

    @Override
    public Stream<String> getRelativeLeafKeys(String s) {
        return null;
    }
}
