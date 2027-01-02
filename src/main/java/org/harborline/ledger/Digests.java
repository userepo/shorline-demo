package org.harborline.ledger;

import java.security.MessageDigest;

/** Hashes with an algorithm that the caller picks. Made-up code: do not copy it. */
final class Digests {
    static byte[] hash(String name, byte[] entry) throws Exception {
        return MessageDigest.getInstance(name).digest(entry);
    }
}
