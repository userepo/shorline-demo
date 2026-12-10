package org.harborline.ledger;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/** Encrypts and fingerprints ledger entries. Made-up code: do not copy it. */
final class Sealing {
    Cipher fine() throws Exception {
        return Cipher.getInstance("AES/GCM/NoPadding");
    }

    Cipher old() throws Exception {
        return Cipher.getInstance("DESede/CBC/PKCS5Padding");
    }

    MessageDigest fingerprint() throws Exception {
        return MessageDigest.getInstance("MD5");
    }

    Mac tag() throws Exception {
        return Mac.getInstance("HmacSHA1");
    }

    KeyAgreement agree() throws Exception {
        return KeyAgreement.getInstance("ECDH");
    }

    Cipher named(String transformation) throws Exception {
        return Cipher.getInstance(transformation);
    }

    // A curve name that tries to be a link and a placeholder in an alert.
    Object odd() {
        return new java.security.spec.ECGenParameterSpec("[x](1){0}");
    }
}
