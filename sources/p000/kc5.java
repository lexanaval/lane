package p000;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kc5 {

    /* JADX INFO: renamed from: a */
    public long f17597a;

    /* JADX INFO: renamed from: b */
    public final SparseLongArray f17598b = new SparseLongArray();

    /* JADX INFO: renamed from: c */
    public final SparseBooleanArray f17599c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d */
    public final ArrayList f17600d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final tu4 f17601e = new tu4();

    /* JADX INFO: renamed from: f */
    public int f17602f = -1;

    /* JADX INFO: renamed from: g */
    public int f17603g = -1;

    /* JADX INFO: renamed from: h */
    public boolean f17604h;

    /* JADX INFO: renamed from: i */
    public boolean f17605i;

    /* JADX INFO: renamed from: j */
    public nq5 f17606j;

    /* JADX INFO: renamed from: a */
    public final void m6168a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f17598b;
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked == 9) {
                int pointerId = motionEvent.getPointerId(0);
                if (sparseLongArray.indexOfKey(pointerId) < 0) {
                    long j = this.f17597a;
                    this.f17597a = 1 + j;
                    sparseLongArray.put(pointerId, j);
                    return;
                }
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (sparseLongArray.indexOfKey(pointerId2) < 0) {
            long j2 = this.f17597a;
            this.f17597a = 1 + j2;
            sparseLongArray.put(pointerId2, j2);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.f17599c.put(pointerId2, true);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6169b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 1) {
            int toolType = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType == this.f17602f && source == this.f17603g) {
                return;
            }
            this.f17602f = toolType;
            this.f17603g = source;
            this.f17599c.clear();
            this.f17598b.clear();
        }
    }

    /* JADX INFO: renamed from: c */
    public final d65 m6170c(MotionEvent motionEvent, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        int actionIndex;
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = this.f17599c;
        if (actionMasked == 3 || actionMasked == 4) {
            this.f17598b.clear();
            sparseBooleanArray.clear();
            this.f17604h = false;
            this.f17605i = false;
            this.f17606j = null;
            return null;
        }
        m6169b(motionEvent);
        m6168a(motionEvent);
        boolean z = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z2 = actionMasked == 8;
        if (z) {
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        if (actionMasked != 1) {
            actionIndex = actionMasked != 6 ? -1 : motionEvent.getActionIndex();
        } else {
            actionIndex = 0;
        }
        ArrayList arrayList = this.f17600d;
        arrayList.clear();
        if (motionEvent.getActionMasked() == 0) {
            boolean z3 = Build.VERSION.SDK_INT >= 34 && (motionEvent.getClassification() == 3 || motionEvent.getClassification() == 5);
            boolean z4 = motionEvent.getButtonState() == 0 && (motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584));
            if (z3 || z4) {
                this.f17604h = true;
            }
        }
        if (Build.VERSION.SDK_INT < 34 || !(motionEvent.getClassification() == 3 || motionEvent.getClassification() == 5)) {
            this.f17605i = false;
            int pointerCount = motionEvent.getPointerCount();
            int i = 0;
            while (i < pointerCount) {
                arrayList.add(m6171d(viewTreeObserverOnGlobalLayoutListenerC0429lj, motionEvent, null, i, (z || i == actionIndex || (z2 && motionEvent.getButtonState() == 0)) ? false : true));
                i++;
            }
        } else {
            if (motionEvent.getClassification() == 5 && motionEvent.getPointerCount() == 1) {
                if (motionEvent.getActionMasked() == 1) {
                    this.f17604h = false;
                    this.f17605i = false;
                    this.f17606j = null;
                }
                m6172e(motionEvent);
                return null;
            }
            this.f17605i = true;
            if (motionEvent.getActionMasked() == 0) {
                this.f17606j = new nq5((((long) Float.floatToRawIntBits(motionEvent.getRawX(0))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY(0))) & 4294967295L));
            } else if (motionEvent.getActionMasked() == 5 && motionEvent.getClassification() == 5 && motionEvent.getPointerCount() == 2) {
                this.f17606j = new nq5((((long) Float.floatToRawIntBits((motionEvent.getRawX(1) + motionEvent.getRawX(0)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((motionEvent.getRawY(1) + motionEvent.getRawY(0)) / 2.0f)) & 4294967295L));
            }
            arrayList.add(m6171d(viewTreeObserverOnGlobalLayoutListenerC0429lj, motionEvent, this.f17606j, 0, false));
        }
        if (motionEvent.getActionMasked() == 1) {
            this.f17604h = false;
            this.f17605i = false;
            this.f17606j = null;
        }
        m6172e(motionEvent);
        motionEvent.getEventTime();
        return new d65((Object) arrayList, (Object) motionEvent, (byte) 22);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:59:0x0176  */
    /* JADX WARN: Code duplicated, block: B:63:0x0186  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x017e A[EDGE_INSN: B:81:0x017e->B:61:0x017e BREAK  A[LOOP:0: B:42:0x00e9->B:60:0x0178], SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final pt6 m6171d(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, MotionEvent motionEvent, nq5 nq5Var, int i, boolean z) {
        long jValueAt;
        char c;
        long j;
        long jM6857u;
        long j2;
        long jM6842K;
        int toolType;
        int i2;
        int historySize;
        char c2;
        int i3;
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        int i4;
        int i5;
        float fFloatValue;
        Float fValueOf;
        float historicalX;
        int i6;
        int pointerId = motionEvent.getPointerId(i);
        SparseLongArray sparseLongArray = this.f17598b;
        int iIndexOfKey = sparseLongArray.indexOfKey(pointerId);
        if (iIndexOfKey >= 0) {
            jValueAt = sparseLongArray.valueAt(iIndexOfKey);
        } else {
            long j3 = this.f17597a;
            this.f17597a = 1 + j3;
            sparseLongArray.put(pointerId, j3);
            jValueAt = j3;
        }
        float pressure = motionEvent.getPressure(i);
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(motionEvent.getX(i))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY(i))) & 4294967295L);
        if (i != 0) {
            c = ' ';
            j = 4294967295L;
            if (Build.VERSION.SDK_INT >= 29) {
                if (nq5Var != null) {
                    jM6857u = nq5Var.f24231a;
                } else {
                    jM6857u = (((long) Float.floatToRawIntBits(motionEvent.getRawX(i))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY(i))) & 4294967295L);
                }
                jM6842K = viewTreeObserverOnGlobalLayoutListenerC0429lj.m6842K(jM6857u);
            } else {
                jM6857u = viewTreeObserverOnGlobalLayoutListenerC0429lj.m6857u(jFloatToRawIntBits3);
                j2 = jFloatToRawIntBits3;
            }
            toolType = motionEvent.getToolType(i);
            if (toolType != 0) {
                i6 = 2;
                if (toolType == 1) {
                    i2 = ((!motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584)) && (!this.f17604h || this.f17605i)) ? i6 : 1;
                } else if (toolType != 2) {
                    if (toolType != 3) {
                        i6 = 4;
                        if (toolType != 4) {
                            i2 = 0;
                        }
                    }
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 0;
            }
            ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            c2 = c;
            i3 = 0;
            while (true) {
                long jFloatToRawIntBits4 = 0;
                if (i3 < historySize) {
                    break;
                }
                historicalX = motionEvent.getHistoricalX(i, i3);
                float historicalY = motionEvent.getHistoricalY(i, i3);
                if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) >= 2139095040 && (Float.floatToRawIntBits(historicalY) & Integer.MAX_VALUE) < 2139095040) {
                    long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(historicalX)) << c2) | (((long) Float.floatToRawIntBits(historicalY)) & j);
                    long historicalEventTime = motionEvent.getHistoricalEventTime(i3);
                    float historicalAxisValue = motionEvent.getHistoricalAxisValue(52, i, i3);
                    fValueOf = historicalAxisValue > 0.0f ? Float.valueOf(historicalAxisValue) : null;
                    float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 1.0f;
                    if (Build.VERSION.SDK_INT >= 29 && motionEvent.getClassification() == 3) {
                        jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(50, i, i3))) << c2) | (((long) Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(51, i, i3))) & j);
                    }
                    arrayList.add(new uf3(historicalEventTime, jFloatToRawIntBits5, fFloatValue2, jFloatToRawIntBits4, jFloatToRawIntBits5));
                }
                i3++;
                historySize = historySize;
            }
            if (motionEvent.getActionMasked() == 8) {
                jFloatToRawIntBits = 0;
                jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(10))) << c2) | (((long) Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + 0.0f)) & j);
            } else {
                jFloatToRawIntBits = 0;
                jFloatToRawIntBits2 = 0;
            }
            i4 = Build.VERSION.SDK_INT;
            if (i4 >= 29 || motionEvent.getClassification() != 5) {
                i5 = 29;
                fFloatValue = 1.0f;
            } else {
                float axisValue = motionEvent.getAxisValue(52, i);
                fValueOf = axisValue > 0.0f ? Float.valueOf(axisValue) : null;
                if (fValueOf != null) {
                    fFloatValue = fValueOf.floatValue();
                    i5 = 29;
                } else {
                    i5 = 29;
                    fFloatValue = 1.0f;
                }
            }
            if (i4 >= i5 && motionEvent.getClassification() == 3) {
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(51, i))) & j) | (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(50, i))) << c2);
            }
            return new pt6(jValueAt, motionEvent.getEventTime(), jM6857u, j2, z, pressure, i2, this.f17599c.get(motionEvent.getPointerId(i), false), arrayList, jFloatToRawIntBits2, fFloatValue, jFloatToRawIntBits, jFloatToRawIntBits3);
        }
        if (nq5Var != null) {
            jM6857u = nq5Var.f24231a;
            c = ' ';
            j = 4294967295L;
        } else {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            long jFloatToRawIntBits6 = Float.floatToRawIntBits(rawX);
            int iFloatToRawIntBits = Float.floatToRawIntBits(rawY);
            c = ' ';
            j = 4294967295L;
            jM6857u = (jFloatToRawIntBits6 << 32) | (((long) iFloatToRawIntBits) & 4294967295L);
        }
        jM6842K = viewTreeObserverOnGlobalLayoutListenerC0429lj.m6842K(jM6857u);
        j2 = jM6842K;
        toolType = motionEvent.getToolType(i);
        if (toolType != 0) {
            i6 = 2;
            if (toolType == 1) {
                if (toolType != 2) {
                    if (toolType != 3) {
                        i6 = 4;
                        if (toolType != 4) {
                            i2 = 0;
                        }
                    }
                } else {
                    i2 = 3;
                }
            } else if (motionEvent.isFromSource(8194)) {
            }
        } else {
            i2 = 0;
        }
        ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
        historySize = motionEvent.getHistorySize();
        c2 = c;
        i3 = 0;
        while (true) {
            long jFloatToRawIntBits7 = 0;
            if (i3 < historySize) {
                break;
                break;
            }
            historicalX = motionEvent.getHistoricalX(i, i3);
            float historicalY2 = motionEvent.getHistoricalY(i, i3);
            if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) >= 2139095040) {
            }
            i3++;
            historySize = historySize;
        }
        if (motionEvent.getActionMasked() == 8) {
            jFloatToRawIntBits = 0;
            jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(10))) << c2) | (((long) Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + 0.0f)) & j);
        } else {
            jFloatToRawIntBits = 0;
            jFloatToRawIntBits2 = 0;
        }
        i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            i5 = 29;
            fFloatValue = 1.0f;
        } else {
            i5 = 29;
            fFloatValue = 1.0f;
        }
        if (i4 >= i5) {
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(51, i))) & j) | (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(50, i))) << c2);
        }
        return new pt6(jValueAt, motionEvent.getEventTime(), jM6857u, j2, z, pressure, i2, this.f17599c.get(motionEvent.getPointerId(i), false), arrayList2, jFloatToRawIntBits2, fFloatValue, jFloatToRawIntBits, jFloatToRawIntBits3);
    }

    /* JADX INFO: renamed from: e */
    public final void m6172e(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = this.f17599c;
        SparseLongArray sparseLongArray = this.f17598b;
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!sparseBooleanArray.get(pointerId, false)) {
                sparseLongArray.delete(pointerId);
                sparseBooleanArray.delete(pointerId);
            }
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount = motionEvent.getPointerCount();
                int i = 0;
                while (true) {
                    if (i >= pointerCount) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    } else if (motionEvent.getPointerId(i) == iKeyAt) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
    }
}
