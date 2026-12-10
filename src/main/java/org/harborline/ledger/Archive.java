package org.harborline.ledger;

import java.security.KeyFactory;
import java.security.MessageDigest;

/** Added by a pull request, to show the alerts on it. Made-up code: do not copy it. */
final class Archive {
    MessageDigest checksum() throws Exception {
        return MessageDigest.getInstance("SHA-1");
    }

    KeyFactory keys() throws Exception {
        return KeyFactory.getInstance("DSA");
    }
}
