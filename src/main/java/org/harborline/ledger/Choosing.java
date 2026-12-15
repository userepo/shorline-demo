package org.harborline.ledger;

import java.security.MessageDigest;
import java.security.Signature;

/** Picks an algorithm by a flag. Made-up code: do not copy it. */
final class Choosing {
    Signature signer(boolean strong) throws Exception {
        return Signature.getInstance(strong ? "SHA512withRSA" : "SHA256withRSA");
    }

    MessageDigest digest(boolean oldest) throws Exception {
        return MessageDigest.getInstance(oldest ? "MD5" : "SHA-1");
    }
}
