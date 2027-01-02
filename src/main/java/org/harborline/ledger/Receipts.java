package org.harborline.ledger;

/** Hashes receipts. Made-up code: do not copy it. */
final class Receipts {
    byte[] number(byte[] receipt) throws Exception {
        return Digests.hash("SHA-1", receipt);
    }

    byte[] stamp(byte[] receipt) throws Exception {
        return Stamps.stamp("MD5", receipt);
    }
}
