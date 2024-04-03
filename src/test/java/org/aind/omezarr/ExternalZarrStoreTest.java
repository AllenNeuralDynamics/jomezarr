package org.aind.omezarr;

import org.aind.omezarr.zarr.ExternalZarrStore;
import org.junit.Assert;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;

public class ExternalZarrStoreTest {
    @Test
    public void TestStreamDeserialization() throws IOException, URISyntaxException {
        URL resourceUrl = ClassLoader.getSystemResource("omezarrzattr.json");

        FileWrapperStore store = new FileWrapperStore(resourceUrl);

        OmeZarrGroup group = OmeZarrGroupFactory.open(store);

        Assert.assertNotNull(group);

        Assert.assertNull(group.getRootPath());
    }

    private static class FileWrapperStore extends ExternalZarrStore {
        private URL root;

        public FileWrapperStore(URL root) {
            super("");

            this.root = root;
        }

        @Override
        public boolean exists(String s) {
            return true;
        }

        @Override
        public InputStream getInputStream(String s) {
            try {
                return root.openStream();
            } catch (IOException ignored) {
                return null;
            }
        }
    }
}
