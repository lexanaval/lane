package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class du5 extends su5 {

    /* JADX INFO: renamed from: c */
    public static final du5 f6710c = new du5(1, 0, 2);

    @Override // p000.su5
    /* JADX INFO: renamed from: a */
    public final void mo626a(ob1 ob1Var, InterfaceC0445lz interfaceC0445lz, jc8 jc8Var, xl7 xl7Var, tu5 tu5Var) {
        int[] iArr;
        e93 e93Var;
        int iM5585c;
        int iM7933c = ob1Var.m7933c(0);
        if (jc8Var.f16043n != 0) {
            xi1.m12177a("Cannot move a group while inserting");
        }
        if (iM7933c < 0) {
            xi1.m12177a("Parameter offset is out of bounds");
        }
        if (iM7933c != 0) {
            int i = jc8Var.f16049t;
            int i2 = jc8Var.f16051v;
            int i3 = jc8Var.f16050u;
            int i4 = i;
            while (true) {
                iArr = jc8Var.f16031b;
                if (iM7933c <= 0) {
                    break;
                }
                i4 += iArr[(jc8Var.m5598q(i4) * 5) + 3];
                if (i4 > i3) {
                    xi1.m12177a("Parameter offset is out of bounds");
                }
                iM7933c--;
            }
            int i5 = iArr[(jc8Var.m5598q(i4) * 5) + 3];
            int iM5588f = jc8Var.m5588f(jc8Var.f16031b, jc8Var.m5598q(jc8Var.f16049t));
            int iM5588f2 = jc8Var.m5588f(jc8Var.f16031b, jc8Var.m5598q(i4));
            int i6 = i4 + i5;
            int iM5588f3 = jc8Var.m5588f(jc8Var.f16031b, jc8Var.m5598q(i6));
            int i7 = iM5588f3 - iM5588f2;
            jc8Var.m5604w(i7, Math.max(jc8Var.f16049t - 1, 0));
            jc8Var.m5603v(i5);
            int[] iArr2 = jc8Var.f16031b;
            int iM5598q = jc8Var.m5598q(i6) * 5;
            r00.m9107q(jc8Var.m5598q(i) * 5, iM5598q, (i5 * 5) + iM5598q, iArr2, iArr2);
            if (i7 > 0) {
                Object[] objArr = jc8Var.f16032c;
                int iM5589g = jc8Var.m5589g(iM5588f2 + i7);
                System.arraycopy(objArr, iM5589g, objArr, iM5588f, jc8Var.m5589g(iM5588f3 + i7) - iM5589g);
            }
            int i8 = iM5588f2 + i7;
            int i9 = i8 - iM5588f;
            int i10 = jc8Var.f16040k;
            int i11 = jc8Var.f16041l;
            int length = jc8Var.f16032c.length;
            int i12 = jc8Var.f16042m;
            int i13 = i + i5;
            int i14 = i;
            while (i14 < i13) {
                int iM5598q2 = jc8Var.m5598q(i14);
                int i15 = i9;
                int[] iArr3 = iArr2;
                iArr3[(iM5598q2 * 5) + 4] = jc8.m5561h(jc8.m5561h(jc8Var.m5588f(iArr2, iM5598q2) - i15, i12 < iM5598q2 ? 0 : i10, i11, length), jc8Var.f16040k, jc8Var.f16041l, jc8Var.f16032c.length);
                i14++;
                i9 = i15;
                iArr2 = iArr3;
                i10 = i10;
            }
            int i16 = i6 + i5;
            int iM5596o = jc8Var.m5596o();
            int iM4970b = ic8.m4970b(jc8Var.f16033d, i6, iM5596o);
            ArrayList arrayList = new ArrayList();
            if (iM4970b >= 0) {
                while (iM4970b < jc8Var.f16033d.size() && (iM5585c = jc8Var.m5585c((e93Var = (e93) jc8Var.f16033d.get(iM4970b)))) >= i6 && iM5585c < i16) {
                    arrayList.add(e93Var);
                }
            }
            int i17 = i - i6;
            int size = arrayList.size();
            for (int i18 = 0; i18 < size; i18++) {
                e93 e93Var2 = (e93) arrayList.get(i18);
                int iM5585c2 = jc8Var.m5585c(e93Var2) + i17;
                if (iM5585c2 >= jc8Var.f16036g) {
                    e93Var2.f7356a = -(iM5596o - iM5585c2);
                } else {
                    e93Var2.f7356a = iM5585c2;
                }
                jc8Var.f16033d.add(ic8.m4970b(jc8Var.f16033d, iM5585c2, iM5596o), e93Var2);
            }
            if (jc8Var.m5570H(i6, i5)) {
                xi1.m12177a("Unexpectedly removed anchors");
            }
            jc8Var.m5593l(i2, jc8Var.f16050u, i);
            if (i7 > 0) {
                jc8Var.m5571I(i8, i7, i6 - 1);
            }
        }
    }
}
