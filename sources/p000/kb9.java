package p000;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kb9 extends fv0 {

    /* JADX INFO: renamed from: b */
    public final byte[] f17574b;

    /* JADX INFO: renamed from: c */
    public final DatagramPacket f17575c;

    /* JADX INFO: renamed from: d */
    public Uri f17576d;

    /* JADX INFO: renamed from: e */
    public DatagramSocket f17577e;

    /* JADX INFO: renamed from: f */
    public MulticastSocket f17578f;

    /* JADX INFO: renamed from: g */
    public InetAddress f17579g;

    /* JADX INFO: renamed from: h */
    public boolean f17580h;

    /* JADX INFO: renamed from: i */
    public int f17581i;

    public kb9() {
        super(true);
        byte[] bArr = new byte[2000];
        this.f17574b = bArr;
        this.f17575c = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // p000.dv1
    /* JADX INFO: renamed from: a */
    public final long mo630a(fv1 fv1Var) throws ut2 {
        Uri uri = fv1Var.f10059a;
        this.f17576d = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f17576d.getPort();
        m3674e();
        try {
            this.f17579g = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f17579g, port);
            if (this.f17579g.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f17578f = multicastSocket;
                multicastSocket.joinGroup(this.f17579g);
                this.f17577e = this.f17578f;
            } else {
                this.f17577e = new DatagramSocket(inetSocketAddress);
            }
            this.f17577e.setSoTimeout(8000);
            this.f17580h = true;
            m3675f(fv1Var);
            return -1L;
        } catch (IOException e) {
            throw new ut2(e);
        } catch (SecurityException e2) {
            throw new ut2(e2);
        }
    }

    @Override // p000.dv1
    public final void close() {
        this.f17576d = null;
        MulticastSocket multicastSocket = this.f17578f;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f17579g;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f17578f = null;
        }
        DatagramSocket datagramSocket = this.f17577e;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f17577e = null;
        }
        this.f17579g = null;
        this.f17581i = 0;
        if (this.f17580h) {
            this.f17580h = false;
            m3673d();
        }
    }

    @Override // p000.dv1
    public final int read(byte[] bArr, int i, int i2) throws ut2 {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f17581i;
        DatagramPacket datagramPacket = this.f17575c;
        if (i3 == 0) {
            try {
                DatagramSocket datagramSocket = this.f17577e;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                this.f17581i = datagramPacket.getLength();
                m3672c();
            } catch (SocketTimeoutException e) {
                throw new ut2(e);
            } catch (IOException e2) {
                throw new ut2(e2);
            }
        }
        int length = datagramPacket.getLength();
        int i4 = this.f17581i;
        int iMin = Math.min(i4, i2);
        System.arraycopy(this.f17574b, length - i4, bArr, i, iMin);
        this.f17581i -= iMin;
        return iMin;
    }
}
