package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class je7 extends fv0 {

    /* JADX INFO: renamed from: b */
    public final Context f16116b;

    /* JADX INFO: renamed from: c */
    public AssetFileDescriptor f16117c;

    /* JADX INFO: renamed from: d */
    public FileInputStream f16118d;

    /* JADX INFO: renamed from: e */
    public long f16119e;

    /* JADX INFO: renamed from: f */
    public boolean f16120f;

    public je7(Context context) {
        super(false);
        this.f16116b = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    @Override // p000.dv1
    /* JADX INFO: renamed from: a */
    public final long mo630a(fv1 fv1Var) throws ie7 {
        Resources resourcesForApplication;
        int identifier;
        int i;
        Resources resources;
        m3674e();
        Uri uriNormalizeScheme = fv1Var.f10059a.normalizeScheme();
        boolean zEquals = TextUtils.equals("rawresource", uriNormalizeScheme.getScheme());
        Context context = this.f16116b;
        if (zEquals) {
            resources = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new ie7("rawresource:// URI must have exactly one path element, found " + pathSegments.size(), null);
            }
            try {
                i = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new ie7("Resource identifier must be an integer.", null);
            }
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new ie7("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null);
            }
            String path = uriNormalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e) {
                    throw new ie7("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e);
                }
            }
            if (path.matches("\\d+")) {
                try {
                    identifier = Integer.parseInt(path);
                } catch (NumberFormatException unused2) {
                    throw new ie7("Resource identifier must be an integer.", null);
                }
            } else {
                identifier = resourcesForApplication.getIdentifier(ml1.m7224l(packageName, ":", path), "raw", null);
                if (identifier == 0) {
                    throw new ie7("Resource not found.", null);
                }
            }
            i = identifier;
            resources = resourcesForApplication;
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(i);
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new ie7("Resource is compressed: " + uriNormalizeScheme, null);
            }
            this.f16117c = assetFileDescriptorOpenRawResourceFd;
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(this.f16117c.getFileDescriptor());
            this.f16118d = fileInputStream;
            try {
                if (length != -1 && 0 > length) {
                    throw new ie7(null, null);
                }
                long startOffset = this.f16117c.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset) - startOffset;
                if (jSkip != 0) {
                    throw new ie7(null, null);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.f16119e = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f16119e = size;
                        if (size < 0) {
                            throw new ie7(null, null);
                        }
                    }
                } else {
                    long j = length - jSkip;
                    this.f16119e = j;
                    if (j < 0) {
                        throw new eb1();
                    }
                }
                this.f16120f = true;
                m3675f(fv1Var);
                return this.f16119e;
            } catch (ie7 e2) {
                throw e2;
            } catch (IOException e3) {
                throw new ie7(null, e3);
            }
        } catch (Resources.NotFoundException e4) {
            throw new ie7(null, e4);
        }
    }

    @Override // p000.dv1
    public final void close() {
        try {
            try {
                FileInputStream fileInputStream = this.f16118d;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f16118d = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f16117c;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                        this.f16117c = null;
                        if (this.f16120f) {
                            this.f16120f = false;
                            m3673d();
                        }
                    } catch (IOException e) {
                        throw new ie7(null, e);
                    }
                } catch (Throwable th) {
                    this.f16117c = null;
                    if (this.f16120f) {
                        this.f16120f = false;
                        m3673d();
                    }
                    throw th;
                }
            } catch (IOException e2) {
                throw new ie7(null, e2);
            }
        } catch (Throwable th2) {
            this.f16118d = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f16117c;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f16117c = null;
                    if (this.f16120f) {
                        this.f16120f = false;
                        m3673d();
                    }
                    throw th2;
                } catch (IOException e3) {
                    throw new ie7(null, e3);
                }
            } catch (Throwable th3) {
                this.f16117c = null;
                if (this.f16120f) {
                    this.f16120f = false;
                    m3673d();
                }
                throw th3;
            }
        }
    }

    @Override // p000.dv1
    public final int read(byte[] bArr, int i, int i2) throws ie7 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f16119e;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new ie7(null, e);
                }
            }
            FileInputStream fileInputStream = this.f16118d;
            String str = fh9.f9454a;
            int i3 = fileInputStream.read(bArr, i, i2);
            long j2 = this.f16119e;
            if (i3 != -1) {
                if (j2 != -1) {
                    this.f16119e = j2 - ((long) i3);
                }
                m3672c();
                return i3;
            }
            if (j2 != -1) {
                throw new ie7("End of stream reached having not read sufficient data.", new EOFException());
            }
        }
        return -1;
    }
}
