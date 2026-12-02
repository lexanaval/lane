package p000;

import android.R;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import android.view.inputmethod.TextAttribute;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vg8 implements InputConnection {

    /* JADX INFO: renamed from: a */
    public final C0288hp f37063a;

    /* JADX INFO: renamed from: b */
    public final kf5 f37064b = new kf5(0, new y73[16]);

    /* JADX INFO: renamed from: c */
    public final cz3 f37065c;

    public vg8(C0288hp c0288hp, EditorInfo editorInfo) {
        this.f37063a = c0288hp;
        cz3 cz3Var = new cz3((InputConnection) this, false);
        gm7 gm7Var = new gm7(this);
        if (editorInfo != null) {
            this.f37065c = new cz3(cz3Var, gm7Var);
        } else {
            fr2.m3614m("editorInfo must be non-null");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final vs8 m11023a() {
        return ((p79) this.f37063a.f13141d).m8327d();
    }

    /* JADX INFO: renamed from: b */
    public final void m11024b(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        ((y3a) this.f37063a.f13139b).f41258b++;
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f37064b.m6253g();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        Objects.toString(completionInfo != null ? completionInfo.getText() : null);
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Objects.toString(inputContentInfo);
        Objects.toString(bundle);
        return this.f37065c.commitContent(inputContentInfo, i, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i, TextAttribute textAttribute) {
        Objects.toString(charSequence);
        Objects.toString(textAttribute);
        this.f37063a.m4645f(new yr3(i, charSequence.toString(), (Build.VERSION.SDK_INT < 37 || textAttribute == null) ? false : textAttribute.isTextSuggestionSelected()));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        C0288hp c0288hp = this.f37063a;
        c0288hp.m4645f(new wr3(i, i2, c0288hp, (byte) 1));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        this.f37063a.m4645f(new vr3(i, i2, (byte) 0));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return ((y3a) this.f37063a.f13139b).m12430d();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        this.f37063a.m4645f(new cn3((byte) 8));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        return TextUtils.getCapsMode(m11023a(), dx8.m2614g(m11023a().f37528l), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        Objects.toString(extractedTextRequest);
        vs8 vs8VarM11023a = m11023a();
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = vs8VarM11023a;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = vs8VarM11023a.f37527k.length();
        extractedText.partialStartOffset = -1;
        long j = vs8VarM11023a.f37528l;
        extractedText.selectionStart = dx8.m2614g(j);
        extractedText.selectionEnd = dx8.m2613f(j);
        extractedText.flags = !nl8.m7642d0(vs8VarM11023a, '\n') ? 1 : 0;
        return extractedText;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (dx8.m2611d(m11023a().f37528l)) {
            return null;
        }
        vs8 vs8VarM11023a = m11023a();
        return vs8VarM11023a.f37527k.subSequence(dx8.m2614g(vs8VarM11023a.f37528l), dx8.m2613f(vs8VarM11023a.f37528l)).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        vs8 vs8VarM11023a = m11023a();
        long j = vs8VarM11023a.f37528l;
        CharSequence charSequence = vs8VarM11023a.f37527k;
        int iM2613f = dx8.m2613f(j);
        int iM2613f2 = dx8.m2613f(vs8VarM11023a.f37528l);
        int length = iM2613f2 + i;
        if (((iM2613f2 ^ length) & (i ^ length)) < 0) {
            length = charSequence.length();
        }
        return charSequence.subSequence(iM2613f, Math.min(length, charSequence.length())).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        vs8 vs8VarM11023a = m11023a();
        int iM2614g = dx8.m2614g(vs8VarM11023a.f37528l);
        int i3 = iM2614g - i;
        if (((i ^ iM2614g) & (iM2614g ^ i3)) < 0) {
            i3 = 0;
        }
        return vs8VarM11023a.f37527k.subSequence(Math.max(0, i3), dx8.m2614g(vs8VarM11023a.f37528l)).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        switch (i) {
            case R.id.selectAll:
                int length = m11023a().f37527k.length();
                C0288hp c0288hp = this.f37063a;
                c0288hp.m4645f(new wr3(c0288hp, 0, length));
                break;
            case R.id.cut:
                m11024b(277);
                break;
            case R.id.copy:
                m11024b(278);
                break;
            case R.id.paste:
                m11024b(279);
                break;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0013  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        if (i != 0) {
            switch (i) {
                case 2:
                    i2 = 2;
                    break;
                case 3:
                    i2 = 3;
                    break;
                case 4:
                    i2 = 4;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    i2 = 6;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    i2 = 7;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    i2 = 5;
                    break;
                default:
                    i2 = 1;
                    break;
            }
        } else {
            i2 = 1;
        }
        vx7 vx7Var = (vx7) this.f37063a.f13143f;
        if (vx7Var != null) {
            ((ot8) vx7Var.f26959i).m8142u1(i2);
        }
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        int i;
        int i2;
        String string;
        sw8 sw8VarM10814c;
        Objects.toString(handwritingGesture);
        Objects.toString(executor);
        Objects.toString(intConsumer);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            byte b = 1;
            int iM13039r = 2;
            if (i3 >= 34) {
                C0288hp c0288hp = this.f37063a;
                p79 p79Var = (p79) c0288hp.f13141d;
                uw8 uw8Var = (uw8) c0288hp.f13145h;
                ft8 ft8Var = (ft8) c0288hp.f13146i;
                zj9 zj9Var = (zj9) c0288hp.f13147j;
                int i4 = 0;
                if (AbstractC0023am.m408q(handwritingGesture)) {
                    SelectGesture selectGestureM5668n = je3.m5668n(handwritingGesture);
                    long jM3794D = fy5.m3794D(uw8Var, v15.m10881M(selectGestureM5668n.getSelectionArea()), selectGestureM5668n.getGranularity() == 1 ? 1 : 0);
                    if (dx8.m2611d(jM3794D)) {
                        iM13039r = zl5.m13039r(p79Var, je3.m5664j(selectGestureM5668n));
                    } else {
                        p79Var.m8331j(jM3794D);
                        if (ft8Var != null) {
                            ft8Var.mo240b();
                        }
                        iM13039r = 1;
                    }
                } else if (je3.m5652B(handwritingGesture)) {
                    DeleteGesture deleteGestureM5663i = je3.m5663i(handwritingGesture);
                    i4 = deleteGestureM5663i.getGranularity() == 1 ? 1 : 0;
                    long jM3794D2 = fy5.m3794D(uw8Var, v15.m10881M(deleteGestureM5663i.getDeletionArea()), i4);
                    if (dx8.m2611d(jM3794D2)) {
                        iM13039r = zl5.m13039r(p79Var, je3.m5664j(deleteGestureM5663i));
                    } else {
                        if (i4 == 1) {
                            jM3794D2 = fy5.m3827p(jM3794D2, p79Var.m8327d());
                        }
                        p79.m8323i(p79Var, "", jM3794D2, false, false, 28);
                        iM13039r = 1;
                    }
                } else if (je3.m5653C(handwritingGesture)) {
                    SelectRangeGesture selectRangeGestureM5669o = je3.m5669o(handwritingGesture);
                    long jM3796F = fy5.m3796F(uw8Var, v15.m10881M(selectRangeGestureM5669o.getSelectionStartArea()), v15.m10881M(selectRangeGestureM5669o.getSelectionEndArea()), selectRangeGestureM5669o.getGranularity() == 1 ? 1 : 0);
                    if (dx8.m2611d(jM3796F)) {
                        iM13039r = zl5.m13039r(p79Var, je3.m5664j(selectRangeGestureM5669o));
                    } else {
                        p79Var.m8331j(jM3796F);
                        if (ft8Var != null) {
                            ft8Var.mo240b();
                        }
                        iM13039r = 1;
                    }
                } else if (je3.m5654D(handwritingGesture)) {
                    DeleteRangeGesture deleteRangeGestureM6201h = ke3.m6201h(handwritingGesture);
                    i4 = deleteRangeGestureM6201h.getGranularity() == 1 ? 1 : 0;
                    long jM3796F2 = fy5.m3796F(uw8Var, v15.m10881M(deleteRangeGestureM6201h.getDeletionStartArea()), v15.m10881M(deleteRangeGestureM6201h.getDeletionEndArea()), i4);
                    if (dx8.m2611d(jM3796F2)) {
                        iM13039r = zl5.m13039r(p79Var, je3.m5664j(deleteRangeGestureM6201h));
                    } else {
                        if (i4 == 1) {
                            jM3796F2 = fy5.m3827p(jM3796F2, p79Var.m8327d());
                        }
                        p79.m8323i(p79Var, "", jM3796F2, false, false, 28);
                        iM13039r = 1;
                    }
                } else if (je3.m5651A(handwritingGesture)) {
                    JoinOrSplitGesture joinOrSplitGestureM5666l = je3.m5666l(handwritingGesture);
                    if (p79Var.f26926a.m11142b() != p79Var.f26926a.m11142b()) {
                        iM13039r = 3;
                    } else {
                        long jM3808R = fy5.m3808R(joinOrSplitGestureM5666l.getJoinOrSplitPoint());
                        sw8 sw8VarM10814c2 = uw8Var.m10814c();
                        int iM3791A = sw8VarM10814c2 != null ? fy5.m3791A(sw8VarM10814c2.f32983b, jM3808R, uw8Var.m10816e(), zj9Var) : -1;
                        if (iM3791A == -1 || ((sw8VarM10814c = uw8Var.m10814c()) != null && fy5.m3800J(sw8VarM10814c, iM3791A))) {
                            iM13039r = zl5.m13039r(p79Var, je3.m5664j(joinOrSplitGestureM5666l));
                        } else {
                            long jM3804N = fy5.m3804N(p79Var.m8327d(), iM3791A);
                            if (dx8.m2611d(jM3804N)) {
                                p79.m8323i(p79Var, " ", jM3804N, false, false, 28);
                            } else {
                                p79.m8323i(p79Var, "", jM3804N, false, false, 28);
                            }
                            iM13039r = 1;
                        }
                    }
                } else if (je3.m5672r(handwritingGesture)) {
                    InsertGesture insertGestureM5665k = je3.m5665k(handwritingGesture);
                    long jM3808R2 = fy5.m3808R(insertGestureM5665k.getInsertionPoint());
                    sw8 sw8VarM10814c3 = uw8Var.m10814c();
                    int iM3791A2 = sw8VarM10814c3 != null ? fy5.m3791A(sw8VarM10814c3.f32983b, jM3808R2, uw8Var.m10816e(), zj9Var) : -1;
                    if (iM3791A2 == -1) {
                        iM13039r = zl5.m13039r(p79Var, je3.m5664j(insertGestureM5665k));
                    } else {
                        p79.m8323i(p79Var, insertGestureM5665k.getTextToInsert(), qr4.m8900c(iM3791A2, iM3791A2), false, false, 28);
                        iM13039r = 1;
                    }
                } else if (je3.m5679y(handwritingGesture)) {
                    RemoveSpaceGesture removeSpaceGestureM5667m = je3.m5667m(handwritingGesture);
                    long jM3792B = fy5.m3792B(uw8Var.m10814c(), fy5.m3808R(removeSpaceGestureM5667m.getStartPoint()), fy5.m3808R(removeSpaceGestureM5667m.getEndPoint()), uw8Var.m10816e(), zj9Var);
                    if (dx8.m2611d(jM3792B)) {
                        iM13039r = zl5.m13039r(p79Var, je3.m5664j(removeSpaceGestureM5667m));
                    } else {
                        String strM8891G = qr4.m8891G(jM3792B, p79Var.m8327d());
                        Pattern patternCompile = Pattern.compile("\\s+");
                        patternCompile.getClass();
                        strM8891G.getClass();
                        Matcher matcher = patternCompile.matcher(strM8891G);
                        matcher.getClass();
                        b15 b15VarM12276k = xo4.m12276k(matcher, 0, strM8891G);
                        if (b15VarM12276k == null) {
                            string = strM8891G.toString();
                            i = -1;
                            i2 = -1;
                        } else {
                            int length = strM8891G.length();
                            StringBuilder sb = new StringBuilder(length);
                            i = -1;
                            while (true) {
                                sb.append((CharSequence) strM8891G, i4, b15VarM12276k.m823b().f28185i);
                                if (i == -1) {
                                    i = b15VarM12276k.m823b().f28185i;
                                }
                                i2 = b15VarM12276k.m823b().f28186j + 1;
                                sb.append((CharSequence) "");
                                i4 = b15VarM12276k.m823b().f28186j + 1;
                                b15VarM12276k = b15VarM12276k.m824c();
                                if (i4 >= length) {
                                    break;
                                } else if (b15VarM12276k == null) {
                                    sb.append((CharSequence) strM8891G, i4, length);
                                    break;
                                }
                            }
                            string = sb.toString();
                        }
                        if (i == -1 || i2 == -1) {
                            iM13039r = zl5.m13039r(p79Var, je3.m5664j(removeSpaceGestureM5667m));
                        } else {
                            int i5 = (int) (jM3792B >> 32);
                            p79.m8323i(p79Var, string.substring(i, string.length() - (dx8.m2612e(jM3792B) - i2)), qr4.m8900c(i5 + i, i5 + i2), false, false, 28);
                            iM13039r = 1;
                        }
                    }
                }
            }
            if (intConsumer == null) {
                return;
            }
            if (executor != null) {
                executor.execute(new RunnableC0293hu(intConsumer, iM13039r, b));
            } else {
                intConsumer.accept(iM13039r);
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        Objects.toString(bundle);
        return this.f37065c.performPrivateCommand(str, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        Objects.toString(previewableHandwritingGesture);
        Objects.toString(cancellationSignal);
        int i = Build.VERSION.SDK_INT;
        if (i >= 34 && i >= 34) {
            C0288hp c0288hp = this.f37063a;
            p79 p79Var = (p79) c0288hp.f13141d;
            uw8 uw8Var = (uw8) c0288hp.f13145h;
            if (AbstractC0023am.m408q(previewableHandwritingGesture)) {
                SelectGesture selectGestureM5668n = je3.m5668n(previewableHandwritingGesture);
                zl5.m13001A(p79Var, fy5.m3794D(uw8Var, v15.m10881M(selectGestureM5668n.getSelectionArea()), selectGestureM5668n.getGranularity() != 1 ? 0 : 1), 0);
            } else if (je3.m5652B(previewableHandwritingGesture)) {
                DeleteGesture deleteGestureM5663i = je3.m5663i(previewableHandwritingGesture);
                zl5.m13001A(p79Var, fy5.m3794D(uw8Var, v15.m10881M(deleteGestureM5663i.getDeletionArea()), deleteGestureM5663i.getGranularity() == 1 ? 1 : 0), 1);
            } else if (je3.m5653C(previewableHandwritingGesture)) {
                SelectRangeGesture selectRangeGestureM5669o = je3.m5669o(previewableHandwritingGesture);
                zl5.m13001A(p79Var, fy5.m3796F(uw8Var, v15.m10881M(selectRangeGestureM5669o.getSelectionStartArea()), v15.m10881M(selectRangeGestureM5669o.getSelectionEndArea()), selectRangeGestureM5669o.getGranularity() != 1 ? 0 : 1), 0);
            } else if (je3.m5654D(previewableHandwritingGesture)) {
                DeleteRangeGesture deleteRangeGestureM6201h = ke3.m6201h(previewableHandwritingGesture);
                zl5.m13001A(p79Var, fy5.m3796F(uw8Var, v15.m10881M(deleteRangeGestureM6201h.getDeletionStartArea()), v15.m10881M(deleteRangeGestureM6201h.getDeletionEndArea()), deleteRangeGestureM6201h.getGranularity() == 1 ? 1 : 0), 1);
            }
            if (cancellationSignal != null) {
                cancellationSignal.setOnCancelListener(new ki1(p79Var, (byte) 2));
            }
            return true;
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0074  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        xf8 xf8Var;
        nn1 nn1Var;
        CursorAnchorInfo cursorAnchorInfoM3666a;
        fu1 fu1Var = (fu1) this.f37063a.f13144g;
        boolean z4 = false;
        boolean z5 = (i & 1) != 0;
        boolean z6 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            z2 = (i & 16) != 0;
            z3 = (i & 8) != 0;
            boolean z7 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z4 = true;
            }
            if (z2 || z3 || z7 || z4) {
                z = z4;
                z4 = z7;
            } else {
                if (i2 >= 34) {
                    z = true;
                    z4 = true;
                } else {
                    z = z4;
                    z4 = true;
                }
                z2 = z4;
            }
            fu1Var.f10010f = z2;
            fu1Var.f10011g = z3;
            fu1Var.f10012h = z4;
            fu1Var.f10013i = z;
            if (z5 && (cursorAnchorInfoM3666a = fu1Var.m3666a()) != null) {
                dz3 dz3Var = fu1Var.f10007c;
                dz3Var.m2686C().updateCursorAnchorInfo((View) dz3Var.f6937j, cursorAnchorInfoM3666a);
            }
            xf8Var = fu1Var.f10009e;
            nn1Var = null;
            if (!z6) {
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                fu1Var.f10009e = null;
                return true;
            }
            if (xf8Var == null && xf8Var.mo892g()) {
                return true;
            }
            fu1Var.f10009e = e65.m2776G(fu1Var.f10008d, null, cp1.f4897l, new C0045b4(fu1Var, nn1Var, (byte) 12), 1);
            return true;
        }
        z = false;
        z2 = true;
        z3 = z2;
        fu1Var.f10010f = z2;
        fu1Var.f10011g = z3;
        fu1Var.f10012h = z4;
        fu1Var.f10013i = z;
        if (z5) {
            dz3 dz3Var2 = fu1Var.f10007c;
            dz3Var2.m2686C().updateCursorAnchorInfo((View) dz3Var2.f6937j, cursorAnchorInfoM3666a);
        }
        xf8Var = fu1Var.f10009e;
        nn1Var = null;
        if (!z6) {
            if (xf8Var == null) {
            }
            fu1Var.f10009e = e65.m2776G(fu1Var.f10008d, null, cp1.f4897l, new C0045b4(fu1Var, nn1Var, (byte) 12), 1);
            return true;
        }
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        fu1Var.f10009e = null;
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        Objects.toString(keyEvent);
        dz3 dz3Var = (dz3) this.f37063a.f13142e;
        dz3Var.m2686C().dispatchKeyEventFromInputMethod((View) dz3Var.f6937j, keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        C0288hp c0288hp = this.f37063a;
        c0288hp.m4645f(new wr3(i, i2, c0288hp, (byte) 2));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x0203  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        ff8 ff8Var;
        k03 rr4Var;
        Objects.toString(charSequence);
        if (charSequence == null) {
            return true;
        }
        String string = charSequence.toString();
        ArrayList arrayList = null;
        Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        if (spanned != null) {
            ArrayList arrayList2 = null;
            for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
                if (obj instanceof BackgroundColorSpan) {
                    ff8Var = new ff8(0L, 0L, null, null, null, null, null, 0L, null, null, null, jo7.m5799f(((BackgroundColorSpan) obj).getBackgroundColor()), null, null, 63487);
                } else if (obj instanceof ForegroundColorSpan) {
                    ff8Var = new ff8(jo7.m5799f(((ForegroundColorSpan) obj).getForegroundColor()), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                } else if (obj instanceof StrikethroughSpan) {
                    ff8Var = new ff8(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, ms8.f22729d, null, 61439);
                } else {
                    byte b = 2;
                    if (obj instanceof StyleSpan) {
                        int style = ((StyleSpan) obj).getStyle();
                        if (style == 1) {
                            ff8Var = new ff8(0L, 0L, p13.f26604p, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531);
                        } else if (style == 2) {
                            ff8Var = new ff8(0L, 0L, null, new j13(1), null, null, null, 0L, null, null, null, 0L, null, null, 65527);
                        } else if (style == 3) {
                            ff8Var = new ff8(0L, 0L, p13.f26604p, new j13(1), null, null, null, 0L, null, null, null, 0L, null, null, 65523);
                        } else {
                            ff8Var = null;
                        }
                    } else if (obj instanceof TypefaceSpan) {
                        TypefaceSpan typefaceSpan = (TypefaceSpan) obj;
                        String family = typefaceSpan.getFamily();
                        if (z14.m12812k(family, "cursive")) {
                            rr4Var = k03.f17104m;
                        } else if (z14.m12812k(family, "monospace")) {
                            rr4Var = k03.f17103l;
                        } else if (z14.m12812k(family, "sans-serif")) {
                            rr4Var = k03.f17101j;
                        } else if (z14.m12812k(family, "serif")) {
                            rr4Var = k03.f17102k;
                        } else {
                            String family2 = typefaceSpan.getFamily();
                            if (family2 == null || family2.length() == 0) {
                                rr4Var = null;
                            } else {
                                Typeface typefaceCreate = Typeface.create(family2, 0);
                                Typeface typeface = Typeface.DEFAULT;
                                if (z14.m12812k(typefaceCreate, typeface) || z14.m12812k(typefaceCreate, Typeface.create(typeface, 0))) {
                                    typefaceCreate = null;
                                }
                                if (typefaceCreate != null) {
                                    rr4Var = new rr4(new rg2(typefaceCreate, b));
                                } else {
                                    rr4Var = null;
                                }
                            }
                        }
                        ff8Var = new ff8(0L, 0L, null, null, null, rr4Var, null, 0L, null, null, null, 0L, null, null, 65503);
                    } else if (obj instanceof UnderlineSpan) {
                        ff8Var = new ff8(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, ms8.f22728c, null, 61439);
                    } else {
                        ff8Var = null;
                    }
                }
                if (ff8Var != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(new C0662rt(spanned.getSpanStart(obj), spanned.getSpanEnd(obj), ff8Var));
                }
            }
            arrayList = arrayList2;
        }
        this.f37063a.m4645f(new xr3(i, string, arrayList, false));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        C0288hp c0288hp = this.f37063a;
        c0288hp.m4645f(new wr3(c0288hp, i, i2));
        ((gt8) c0288hp.f13148k).mo37c(Boolean.FALSE);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        Objects.toString(charSequence);
        if (charSequence == null) {
            return true;
        }
        this.f37063a.m4645f(new yr3(i, charSequence.toString(), false));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i, TextAttribute textAttribute) {
        Objects.toString(charSequence);
        Objects.toString(textAttribute);
        this.f37063a.m4645f(new xr3(i, charSequence.toString(), null, (Build.VERSION.SDK_INT < 37 || textAttribute == null) ? false : textAttribute.isTextSuggestionSelected()));
        return true;
    }
}
