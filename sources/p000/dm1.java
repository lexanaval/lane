package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dm1 extends fv0 {

    /* JADX INFO: renamed from: b */
    public final ContentResolver f6359b;

    /* JADX INFO: renamed from: c */
    public AssetFileDescriptor f6360c;

    /* JADX INFO: renamed from: d */
    public FileInputStream f6361d;

    /* JADX INFO: renamed from: e */
    public long f6362e;

    /* JADX INFO: renamed from: f */
    public boolean f6363f;

    public dm1(Context context) {
        super(false);
        this.f6359b = context.getContentResolver();
    }

    @Override // p000.dv1
    /* JADX INFO: renamed from: a */
    public final long mo630a(fv1 fv1Var) throws cm1 {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uriNormalizeScheme = fv1Var.f10059a.normalizeScheme();
            m3674e();
            boolean zEquals = Objects.equals(uriNormalizeScheme.getScheme(), "content");
            ContentResolver contentResolver = this.f6359b;
            if (zEquals) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
            }
            this.f6360c = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new cm1(new IOException("Could not open file descriptor for: " + uriNormalizeScheme));
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f6361d = fileInputStream;
            if (length != -1 && 0 > length) {
                throw new cm1(null);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(startOffset) - startOffset;
            if (jSkip != 0) {
                throw new cm1(null);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f6362e = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f6362e = jPosition;
                    if (jPosition < 0) {
                        throw new cm1(null);
                    }
                }
            } else {
                long j = length - jSkip;
                this.f6362e = j;
                if (j < 0) {
                    throw new cm1(null);
                }
            }
            this.f6363f = true;
            m3675f(fv1Var);
            return this.f6362e;
        } catch (cm1 e) {
            throw e;
        } catch (IOException e2) {
            throw new cm1(e2);
        }
    }

    @Override // p000.dv1
    public final void close() {
        try {
            try {
                FileInputStream fileInputStream = this.f6361d;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f6361d = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f6360c;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                        this.f6360c = null;
                        if (this.f6363f) {
                            this.f6363f = false;
                            m3673d();
                        }
                    } catch (IOException e) {
                        throw new cm1(e);
                    }
                } catch (Throwable th) {
                    this.f6360c = null;
                    if (this.f6363f) {
                        this.f6363f = false;
                        m3673d();
                    }
                    throw th;
                }
            } catch (IOException e2) {
                throw new cm1(e2);
            }
        } catch (Throwable th2) {
            this.f6361d = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f6360c;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f6360c = null;
                    if (this.f6363f) {
                        this.f6363f = false;
                        m3673d();
                    }
                    throw th2;
                } catch (IOException e3) {
                    throw new cm1(e3);
                }
            } catch (Throwable th3) {
                this.f6360c = null;
                if (this.f6363f) {
                    this.f6363f = false;
                    m3673d();
                }
                throw th3;
            }
        }
    }

    @Override // p000.dv1
    public final int read(byte[] bArr, int i, int i2) throws cm1 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f6362e;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new cm1(e);
                }
            }
            FileInputStream fileInputStream = this.f6361d;
            String str = fh9.f9454a;
            int i3 = fileInputStream.read(bArr, i, i2);
            if (i3 != -1) {
                long j2 = this.f6362e;
                if (j2 != -1) {
                    this.f6362e = j2 - ((long) i3);
                }
                m3672c();
                return i3;
            }
        }
        return -1;
    }
}
