package org.harborline.ledger;

import java.security.KeyPairGenerator;
import java.security.Signature;
import java.security.spec.ECGenParameterSpec;

/** Signs ledger entries. Made-up code: do not copy it. */
final class Signing {
    Signature modern() throws Exception {
        return Signature.getInstance("SHA256withRSA");
    }

    Signature legacy() throws Exception {
        return Signature.getInstance("SHA1withRSA");
    }

    KeyPairGenerator shortKey() throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(1024);
        return generator;
    }

    ECGenParameterSpec curve() {
        return new ECGenParameterSpec("secp256r1");
    }

    Signature postQuantum() throws Exception {
        return Signature.getInstance("ML-DSA-65");
    }
}
