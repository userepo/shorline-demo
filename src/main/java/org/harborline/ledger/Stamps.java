package org.harborline.ledger;

import java.security.MessageDigest;

/** Stamps with an algorithm that the caller picks. Made-up code: do not copy it. */
final class Stamps {
    static byte[] stamp(String name, byte[] entry) throws Exception {
        return MessageDigest.getInstance(name).digest(entry);
    }
}
