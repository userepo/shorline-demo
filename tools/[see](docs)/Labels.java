package org.harborline.ledger;

/** Stamps labels, in a folder whose name reads as a link. Made-up code: do not copy it. */
final class Labels {
    byte[] stamp(byte[] label) throws Exception {
        return Stamps.stamp("MD5", label);
    }
}
