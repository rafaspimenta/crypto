# Java Cryptography Learning Project

A collection of simple Java examples demonstrating various cryptography concepts.

## Examples

### 1. HashExample.java
Basic hashing demonstration:
- SHA-256 hash generation using `MessageDigest`
- Convert hash to hex and Base64 formats

### 2. HashSaltExample.java
Hashing with salt:
- Generate random salt
- Combine password with salt before hashing
- Prevents rainbow table attacks

### 3. KeyedHashExample.java
HMAC (Hash-based Message Authentication Code):
- Generate and verify message authentication codes
- Uses secret key for integrity verification

### 4. SymmetricEncryption.java
Symmetric encryption with AES:
- Encrypt and decrypt data using same key
- Includes initialization vector (IV)
- Uses AES/CBC/PKCS5Padding

### 5. AsymmetricEncryptionExample.java
Public/private key encryption:
- Generate RSA key pairs
- Encrypt with public key, decrypt with private key
- 2048-bit RSA encryption

### 6. AsymmetricEncryptionSignExample.java
Digital signatures:
- Sign messages with private key
- Verify signatures with public key
- RSA with SHA-256

## Key Concepts

- **Hashing**: One-way function (cannot retrieve original data)
- **Salt**: Random data added to prevent rainbow table attacks
- **HMAC**: Hash with secret key for message authentication
- **Symmetric Encryption**: Same key for encryption and decryption
- **Asymmetric Encryption**: Public key encrypts, private key decrypts
- **Digital Signatures**: Verify authenticity and integrity of messages

## Note

⚠️ **For Learning Purposes Only** - Not for production use without proper security review.
