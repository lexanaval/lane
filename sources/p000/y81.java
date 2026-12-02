package p000;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y81 {

    /* JADX INFO: renamed from: a */
    public final fy0 f41506a;

    /* JADX INFO: renamed from: b */
    public final CharsetDecoder f41507b;

    /* JADX INFO: renamed from: c */
    public final ByteBuffer f41508c;

    /* JADX INFO: renamed from: d */
    public boolean f41509d;

    /* JADX INFO: renamed from: e */
    public char f41510e;

    public y81(fy0 fy0Var, Charset charset) {
        byte[] bArr;
        charset.getClass();
        this.f41506a = fy0Var;
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetDecoder charsetDecoderOnUnmappableCharacter = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        charsetDecoderOnUnmappableCharacter.getClass();
        this.f41507b = charsetDecoderOnUnmappableCharacter;
        r21 r21Var = r21.f29796b;
        synchronized (r21Var) {
            g00 g00Var = r21Var.f29797a;
            byte[] bArr2 = (byte[]) (g00Var.isEmpty() ? null : g00Var.removeLast());
            bArr = bArr2 != null ? bArr2 : null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr == null ? new byte[8196] : bArr);
        byteBufferWrap.getClass();
        this.f41508c = byteBufferWrap;
        byteBufferWrap.flip();
    }

    /* JADX INFO: renamed from: a */
    public final int m12503a(char[] cArr, int i, int i2) throws CharacterCodingException {
        int i3;
        CharsetDecoder charsetDecoder;
        char c;
        if (i2 == 0) {
            return 0;
        }
        if (i < 0 || i >= cArr.length || i2 < 0 || i + i2 > cArr.length) {
            fr2.m3610i(cArr.length, tc5.m10178u("Unexpected arguments: ", i, ", ", i2, ", "));
            return 0;
        }
        boolean z = this.f41509d;
        boolean z2 = true;
        if (z) {
            cArr[i] = this.f41510e;
            i++;
            i2--;
            this.f41509d = false;
            if (i2 == 0) {
                return 1;
            }
            z = false;
            i3 = 1;
        } else {
            i3 = 0;
        }
        if (i2 == 1) {
            if (z) {
                this.f41509d = false;
                c = this.f41510e;
            } else {
                char[] cArr2 = new char[2];
                int iM12503a = m12503a(cArr2, 0, 2);
                if (iM12503a == -1) {
                    c = 65535;
                } else if (iM12503a == 1) {
                    c = cArr2[0];
                } else {
                    if (iM12503a != 2) {
                        b85.m945o(iM12503a, "Unreachable state: ");
                        return 0;
                    }
                    this.f41510e = cArr2[1];
                    this.f41509d = true;
                    c = cArr2[0];
                }
            }
            if (c != 65535) {
                cArr[i] = c;
                return i3 + 1;
            }
            if (i3 == 0) {
                return -1;
            }
            return i3;
        }
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr, i, i2);
        if (charBufferWrap.position() != 0) {
            charBufferWrap = charBufferWrap.slice();
        }
        CharBuffer charBuffer = charBufferWrap;
        boolean z3 = false;
        while (true) {
            charsetDecoder = this.f41507b;
            ByteBuffer byteBuffer = this.f41508c;
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, z3);
            if (coderResultDecode.isUnderflow()) {
                if (z3 || !charBuffer.hasRemaining()) {
                    z2 = z3;
                    break;
                }
                byteBuffer.compact();
                try {
                    int iLimit = byteBuffer.limit();
                    int iPosition = byteBuffer.position();
                    int iRemaining = this.f41506a.read(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, iPosition <= iLimit ? iLimit - iPosition : 0);
                    if (iRemaining < 0) {
                        byteBuffer.flip();
                    } else {
                        byteBuffer.position(iPosition + iRemaining);
                        byteBuffer.flip();
                        iRemaining = byteBuffer.remaining();
                    }
                    if (iRemaining < 0) {
                        if (charBuffer.position() == 0 && !byteBuffer.hasRemaining()) {
                            break;
                        }
                        charsetDecoder.reset();
                        z3 = true;
                    } else {
                        continue;
                    }
                } catch (Throwable th) {
                    byteBuffer.flip();
                    throw th;
                }
            } else {
                if (coderResultDecode.isOverflow()) {
                    charBuffer.position();
                    z2 = z3;
                    break;
                }
                coderResultDecode.throwException();
            }
        }
        if (z2) {
            charsetDecoder.reset();
        }
        return (charBuffer.position() != 0 ? charBuffer.position() : -1) + i3;
    }
}
