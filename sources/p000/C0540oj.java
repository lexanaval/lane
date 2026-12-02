package p000;

import android.content.ClipDescription;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.skiy.lane.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: oj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0540oj extends ct7 {

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC0689sj f25514n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0540oj(ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj) {
        super((byte) 2);
        this.f25514n = viewOnAttachStateChangeListenerC0689sj;
    }

    @Override // p000.ct7
    /* JADX INFO: renamed from: b */
    public final void mo2112b(int i, C0931z2 c0931z2, String str, Bundle bundle) {
        this.f25514n.m9851e(i, c0931z2, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0206  */
    /* JADX WARN: Code duplicated, block: B:105:0x021b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0225  */
    /* JADX WARN: Code duplicated, block: B:109:0x0234  */
    /* JADX WARN: Code duplicated, block: B:111:0x0252  */
    /* JADX WARN: Code duplicated, block: B:113:0x025b  */
    /* JADX WARN: Code duplicated, block: B:115:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:119:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:127:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:136:0x0303  */
    /* JADX WARN: Code duplicated, block: B:138:0x030d  */
    /* JADX WARN: Code duplicated, block: B:141:0x031e  */
    /* JADX WARN: Code duplicated, block: B:144:0x034d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0358  */
    /* JADX WARN: Code duplicated, block: B:149:0x0368  */
    /* JADX WARN: Code duplicated, block: B:155:0x0386  */
    /* JADX WARN: Code duplicated, block: B:158:0x038e  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a0 A[LOOP:3: B:157:0x038c->B:160:0x03a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:165:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:167:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:175:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:177:0x040a  */
    /* JADX WARN: Code duplicated, block: B:181:0x042f  */
    /* JADX WARN: Code duplicated, block: B:183:0x043d  */
    /* JADX WARN: Code duplicated, block: B:185:0x0444  */
    /* JADX WARN: Code duplicated, block: B:187:0x0458  */
    /* JADX WARN: Code duplicated, block: B:189:0x046a  */
    /* JADX WARN: Code duplicated, block: B:191:0x0474  */
    /* JADX WARN: Code duplicated, block: B:195:0x048f  */
    /* JADX WARN: Code duplicated, block: B:198:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:200:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:202:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:205:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:206:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:209:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:212:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:214:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:215:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:217:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:220:0x0508  */
    /* JADX WARN: Code duplicated, block: B:223:0x050e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0516  */
    /* JADX WARN: Code duplicated, block: B:226:0x0518  */
    /* JADX WARN: Code duplicated, block: B:228:0x051d  */
    /* JADX WARN: Code duplicated, block: B:231:0x0527  */
    /* JADX WARN: Code duplicated, block: B:236:0x0539  */
    /* JADX WARN: Code duplicated, block: B:238:0x0541  */
    /* JADX WARN: Code duplicated, block: B:241:0x0547  */
    /* JADX WARN: Code duplicated, block: B:242:0x054e  */
    /* JADX WARN: Code duplicated, block: B:246:0x055b  */
    /* JADX WARN: Code duplicated, block: B:249:0x0561  */
    /* JADX WARN: Code duplicated, block: B:251:0x0564  */
    /* JADX WARN: Code duplicated, block: B:254:0x057b A[LOOP:7: B:250:0x0562->B:254:0x057b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:257:0x0583  */
    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:260:0x058e  */
    /* JADX WARN: Code duplicated, block: B:263:0x0596  */
    /* JADX WARN: Code duplicated, block: B:265:0x059a  */
    /* JADX WARN: Code duplicated, block: B:266:0x059f  */
    /* JADX WARN: Code duplicated, block: B:267:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:270:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:273:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:275:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:276:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:279:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:281:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:282:0x05da  */
    /* JADX WARN: Code duplicated, block: B:285:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:288:0x0605  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:291:0x060b  */
    /* JADX WARN: Code duplicated, block: B:292:0x0610  */
    /* JADX WARN: Code duplicated, block: B:295:0x062a  */
    /* JADX WARN: Code duplicated, block: B:297:0x063d  */
    /* JADX WARN: Code duplicated, block: B:299:0x0647  */
    /* JADX WARN: Code duplicated, block: B:300:0x064e  */
    /* JADX WARN: Code duplicated, block: B:303:0x0660  */
    /* JADX WARN: Code duplicated, block: B:304:0x0668  */
    /* JADX WARN: Code duplicated, block: B:307:0x0673  */
    /* JADX WARN: Code duplicated, block: B:310:0x067f  */
    /* JADX WARN: Code duplicated, block: B:313:0x0685  */
    /* JADX WARN: Code duplicated, block: B:315:0x0689  */
    /* JADX WARN: Code duplicated, block: B:318:0x068e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0096  */
    /* JADX WARN: Code duplicated, block: B:322:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:324:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:329:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:331:0x06b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:334:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:337:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:342:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:344:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:347:0x0709  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:350:0x071b  */
    /* JADX WARN: Code duplicated, block: B:352:0x0725  */
    /* JADX WARN: Code duplicated, block: B:355:0x073b  */
    /* JADX WARN: Code duplicated, block: B:358:0x0752  */
    /* JADX WARN: Code duplicated, block: B:361:0x0768  */
    /* JADX WARN: Code duplicated, block: B:365:0x077e  */
    /* JADX WARN: Code duplicated, block: B:366:0x0785  */
    /* JADX WARN: Code duplicated, block: B:368:0x0788  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:371:0x079b  */
    /* JADX WARN: Code duplicated, block: B:375:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:376:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:379:0x07de  */
    /* JADX WARN: Code duplicated, block: B:381:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:389:0x0804  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:391:0x080a  */
    /* JADX WARN: Code duplicated, block: B:398:0x0822  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:400:0x0828  */
    /* JADX WARN: Code duplicated, block: B:402:0x0832  */
    /* JADX WARN: Code duplicated, block: B:404:0x083b  */
    /* JADX WARN: Code duplicated, block: B:406:0x083e  */
    /* JADX WARN: Code duplicated, block: B:409:0x0857  */
    /* JADX WARN: Code duplicated, block: B:416:0x0872  */
    /* JADX WARN: Code duplicated, block: B:419:0x087f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:422:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:424:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:425:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:428:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:431:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:435:0x08db  */
    /* JADX WARN: Code duplicated, block: B:438:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:441:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:444:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:447:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:452:0x0923  */
    /* JADX WARN: Code duplicated, block: B:454:0x0927  */
    /* JADX WARN: Code duplicated, block: B:456:0x092d  */
    /* JADX WARN: Code duplicated, block: B:458:0x093b  */
    /* JADX WARN: Code duplicated, block: B:460:0x093f  */
    /* JADX WARN: Code duplicated, block: B:462:0x094d  */
    /* JADX WARN: Code duplicated, block: B:465:0x0953  */
    /* JADX WARN: Code duplicated, block: B:469:0x095b  */
    /* JADX WARN: Code duplicated, block: B:471:0x0969  */
    /* JADX WARN: Code duplicated, block: B:473:0x097b  */
    /* JADX WARN: Code duplicated, block: B:475:0x098f  */
    /* JADX WARN: Code duplicated, block: B:477:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:481:0x09ab  */
    /* JADX WARN: Code duplicated, block: B:483:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:484:0x09b4  */
    /* JADX WARN: Code duplicated, block: B:486:0x09b8  */
    /* JADX WARN: Code duplicated, block: B:487:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:490:0x09cb  */
    /* JADX WARN: Code duplicated, block: B:492:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:495:0x09f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:498:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:500:0x0a0b  */
    /* JADX WARN: Code duplicated, block: B:502:0x0a19  */
    /* JADX WARN: Code duplicated, block: B:504:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:507:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:50:0x010b  */
    /* JADX WARN: Code duplicated, block: B:510:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:512:0x0a44  */
    /* JADX WARN: Code duplicated, block: B:514:0x0a4f  */
    /* JADX WARN: Code duplicated, block: B:515:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:517:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:520:0x0a60  */
    /* JADX WARN: Code duplicated, block: B:522:0x0a69  */
    /* JADX WARN: Code duplicated, block: B:523:0x0a6c  */
    /* JADX WARN: Code duplicated, block: B:527:0x0a7b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:530:0x0a8b  */
    /* JADX WARN: Code duplicated, block: B:532:0x0a8f  */
    /* JADX WARN: Code duplicated, block: B:534:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:536:0x0aa1  */
    /* JADX WARN: Code duplicated, block: B:539:0x0ab6  */
    /* JADX WARN: Code duplicated, block: B:53:0x0118  */
    /* JADX WARN: Code duplicated, block: B:542:0x0ac0  */
    /* JADX WARN: Code duplicated, block: B:544:0x0ac6  */
    /* JADX WARN: Code duplicated, block: B:547:0x0ad6  */
    /* JADX WARN: Code duplicated, block: B:550:0x0ae6  */
    /* JADX WARN: Code duplicated, block: B:553:0x0af5  */
    /* JADX WARN: Code duplicated, block: B:554:0x0af9  */
    /* JADX WARN: Code duplicated, block: B:557:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:559:0x0b12  */
    /* JADX WARN: Code duplicated, block: B:562:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:565:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:568:0x0b52  */
    /* JADX WARN: Code duplicated, block: B:56:0x0120  */
    /* JADX WARN: Code duplicated, block: B:570:0x0b62  */
    /* JADX WARN: Code duplicated, block: B:572:0x0b72  */
    /* JADX WARN: Code duplicated, block: B:575:0x0b7f  */
    /* JADX WARN: Code duplicated, block: B:577:0x0b90 A[LOOP:10: B:576:0x0b8e->B:577:0x0b90, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:580:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:582:0x0bbf  */
    /* JADX WARN: Code duplicated, block: B:584:0x0bd6  */
    /* JADX WARN: Code duplicated, block: B:587:0x0bdf A[LOOP:12: B:583:0x0bd4->B:587:0x0bdf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0128  */
    /* JADX WARN: Code duplicated, block: B:590:0x0be5  */
    /* JADX WARN: Code duplicated, block: B:592:0x0bf1  */
    /* JADX WARN: Code duplicated, block: B:596:0x0c0a A[LOOP:13: B:595:0x0c08->B:596:0x0c0a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:597:0x0c27  */
    /* JADX WARN: Code duplicated, block: B:599:0x0c30 A[LOOP:14: B:598:0x0c2e->B:599:0x0c30, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:601:0x0c56  */
    /* JADX WARN: Code duplicated, block: B:603:0x0c62  */
    /* JADX WARN: Code duplicated, block: B:606:0x0c6e  */
    /* JADX WARN: Code duplicated, block: B:607:0x0c72  */
    /* JADX WARN: Code duplicated, block: B:610:0x0c7f  */
    /* JADX WARN: Code duplicated, block: B:612:0x0c89  */
    /* JADX WARN: Code duplicated, block: B:613:0x0c8f  */
    /* JADX WARN: Code duplicated, block: B:615:0x0c9c  */
    /* JADX WARN: Code duplicated, block: B:618:0x0ca9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0138  */
    /* JADX WARN: Code duplicated, block: B:623:0x0cc7  */
    /* JADX WARN: Code duplicated, block: B:634:0x0cdc  */
    /* JADX WARN: Code duplicated, block: B:638:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x032a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x03b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0141  */
    /* JADX WARN: Code duplicated, block: B:655:0x0414 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x0483 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0150  */
    /* JADX WARN: Code duplicated, block: B:660:0x0580 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x0570 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x081e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x0819 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x09a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x09a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x0be2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:0x0bdc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0153  */
    /* JADX WARN: Code duplicated, block: B:68:0x0162  */
    /* JADX WARN: Code duplicated, block: B:74:0x0173  */
    /* JADX WARN: Code duplicated, block: B:75:0x0177  */
    /* JADX WARN: Code duplicated, block: B:78:0x0191  */
    /* JADX WARN: Code duplicated, block: B:80:0x0197  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01da  */
    /* JADX WARN: Code duplicated, block: B:97:0x0201  */
    /* JADX WARN: Instruction removed from duplicated block: B:634:0x0cdc, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14, types: [sj] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2, types: [sj] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r2v124 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r2v94, types: [wn2] */
    /* JADX WARN: Type inference failed for: r2v95, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v98, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v56, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r4v173 */
    /* JADX WARN: Type inference failed for: r4v174 */
    /* JADX WARN: Type inference failed for: r4v175 */
    /* JADX WARN: Type inference failed for: r4v176 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r4v27, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r4v82 */
    /* JADX WARN: Type inference failed for: r4v83, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v95, types: [te4] */
    /* JADX WARN: Type inference failed for: r4v96 */
    /* JADX WARN: Type inference failed for: r4v97, types: [te4] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.ct7
    /* JADX INFO: renamed from: l */
    public final C0931z2 mo2120l(int i) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain;
        C0931z2 c0931z2;
        int i2;
        C0931z2 c0931z3;
        h38 h38VarM4373l;
        Integer numValueOf;
        int iIntValue;
        ae5 ae5Var;
        jf8 jf8Var;
        Resources resources;
        c38 c38Var;
        xe5 xe5Var;
        Object objM12116g;
        tr7 tr7Var;
        be5 be5Var;
        jf8 jf8Var2;
        boolean zM5484k;
        List listM4371i;
        int size;
        boolean z;
        int i3;
        int i4;
        int i5;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C0699st c0699stM6266A;
        tr7 tr7Var2;
        c38 c38Var2;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        C0931z2 c0931z4;
        ?? r0;
        ?? r1;
        n38 n38Var;
        ?? r2;
        String strM6303z;
        Object objM12116g2;
        vz8 vz8Var;
        Object objM12116g3;
        Boolean bool;
        tr7 tr7Var3;
        int i6;
        c38 c38Var3;
        Object objM12116g4;
        List list;
        ?? r3;
        Object objM12116g5;
        String str;
        Object objM12116g6;
        C0931z2 c0931z5;
        Object objM12116g7;
        int i7;
        Object objM12116g8;
        Boolean bool2;
        Object objM12116g9;
        Integer num;
        int iIntValue2;
        n38 n38Var2;
        ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj;
        ?? r13;
        h38 h38VarM4373l2;
        Object objM12116g10;
        mr4 mr4Var;
        C0191f2 c0191f2;
        C0191f2 c0191f3;
        C0191f2 c0191f4;
        String strM9838o;
        ArrayList arrayList;
        CharSequence charSequenceM12860e;
        da7 da7Var;
        Object objM12116g11;
        ux7 ux7Var;
        ux7 ux7Var2;
        int i8;
        CharSequence charSequence;
        c38 c38Var4;
        boolean zM6269D;
        int iM262d;
        ?? r4;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj;
        int iM262d2;
        String str2;
        C0931z2 c0931z6;
        AbstractC0179er abstractC0179erM1327A;
        AbstractC0179er abstractC0179erM1327A2;
        C0191f2 c0191f5;
        C0191f2 c0191f6;
        C0191f2 c0191f7;
        n38 n38Var3;
        List list2;
        int size2;
        be5 be5Var2;
        int i9;
        jf8 jf8Var3;
        int i10;
        le5 le5VarM535a;
        jf8 jf8Var4;
        int size3;
        int i11;
        le5 le5Var;
        be5 be5Var3;
        int[] iArr;
        int i12;
        ArrayList arrayList2;
        int size4;
        int i13;
        int size5;
        int i14;
        iu1 iu1Var;
        String str3;
        int iM6780e;
        int[] iArr2;
        int i15;
        int i16;
        int i17;
        int i18;
        Object objM12116g12;
        Object objM12116g13;
        Object objM12116g14;
        boolean zM9841u;
        ce4 ce4Var;
        te4 te4Var;
        C0746u2 c0746u2;
        C0746u2 c0746u3;
        Object objM12116g15;
        h38 h38VarM4373l3;
        Object objM12116g16;
        Object objM12116g17;
        ub1 ub1Var;
        ArrayList arrayList3;
        List listM4371i2;
        int size6;
        int i19;
        int i20;
        boolean zM2789m;
        int i21;
        int i22;
        Object objM12116g18;
        h38 h38Var;
        C0191f2 c0191f8;
        float f;
        fb1 fb1Var;
        n38 n38Var4;
        float f2;
        float f3;
        float f4;
        C0191f2 c0191f9;
        ?? r5;
        List list3;
        ?? M10252u;
        c38 c38VarM10254w;
        boolean zM12812k;
        Object objM12116g19;
        c38 c38VarM10254w2;
        C0191f2 c0191f10;
        C0191f2 c0191f11;
        C0191f2 c0191f12;
        C0191f2 c0191f13;
        ClipDescription primaryClipDescription;
        boolean zHasMimeType;
        boolean z2;
        boolean z3;
        byte b;
        boolean z4;
        int i23;
        int iM262d3;
        h38 h38VarM4373l4;
        boolean zBooleanValue;
        c38 c38Var5;
        n38 n38Var5;
        boolean zBooleanValue2;
        Object objM12116g20;
        e42 density;
        j05 j05Var;
        SpannableString spannableString;
        List list4;
        ArrayList arrayList4;
        SpannableString spannableString2;
        ?? arrayList5;
        ?? arrayList6;
        int size7;
        int i24;
        int size8;
        int i25;
        List listM9920a;
        int size9;
        int i26;
        C0662rt c0662rt;
        int i27;
        Object obj;
        int i28;
        uo4 uo4Var;
        WeakHashMap weakHashMap;
        Object th1Var;
        C0662rt c0662rt2;
        to4 to4Var;
        WeakHashMap weakHashMap2;
        Object uRLSpan;
        wd9 wd9Var;
        WeakHashMap weakHashMap3;
        Object uRLSpan2;
        int size10;
        int i29;
        C0662rt c0662rt3;
        bj9 bj9Var;
        int i30;
        int i31;
        int size11;
        int i32;
        C0662rt c0662rt4;
        int size12;
        int i33;
        int i34;
        int i35;
        long jMo2154b;
        p13 p13Var;
        j13 j13Var;
        ew8 ew8Var;
        long j;
        ms8 ms8Var;
        dw8 dw8Var;
        long jMo2154b2;
        dw8 uc1Var;
        SpannableString spannableString3;
        p13 p13Var2;
        int i36;
        int i37;
        int i38;
        h38 h38Var2;
        n04 n04VarM9860n;
        int i39;
        AbstractC0179er abstractC0179er;
        j38 j38Var;
        boolean zM12812k2;
        h38 h38Var3;
        byte b2;
        byte b3;
        String strM1331E;
        Object parentForAccessibility;
        View view;
        ?? r14;
        ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj2 = this.f25514n;
        AccessibilityManager accessibilityManager = viewOnAttachStateChangeListenerC0689sj2.f32410o;
        be5 be5Var4 = ViewOnAttachStateChangeListenerC0689sj.f32385V;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj2 = viewOnAttachStateChangeListenerC0689sj2.f32407l;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj2.getComposeViewContext().m9288d().mo1185g().f29073h == en4.f8023i) {
            if (accessibilityManager.isEnabled()) {
                c0931z6 = null;
            } else {
                c0931z6 = new C0931z2(AccessibilityNodeInfo.obtain());
            }
            r14 = viewOnAttachStateChangeListenerC0689sj2;
            i7 = i;
        } else {
            j38 j38Var2 = (j38) viewOnAttachStateChangeListenerC0689sj2.m9860n().m7396b(i);
            if (j38Var2 == null) {
                if (accessibilityManager.isEnabled()) {
                    c0931z6 = null;
                } else {
                    c0931z6 = new C0931z2(AccessibilityNodeInfo.obtain());
                }
                r14 = viewOnAttachStateChangeListenerC0689sj2;
                i7 = i;
            } else {
                h38 h38Var4 = j38Var2.f15647a;
                c38 c38VarM4372k = h38Var4.m4372k();
                te4 te4Var2 = h38Var4.f12123c;
                Object objM12116g21 = c38VarM4372k.f3627i.m12116g(l38.f19085o);
                if (objM12116g21 == null) {
                    objM12116g21 = null;
                }
                boolean zM12812k3 = z14.m12812k(objM12116g21, Boolean.TRUE);
                if (!zM12812k3) {
                    accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                    c0931z2 = new C0931z2(accessibilityNodeInfoObtain);
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 34) {
                        AbstractC0337j2.m5486m(accessibilityNodeInfoObtain, zM12812k3);
                    } else {
                        c0931z2.m12861f(64, zM12812k3);
                    }
                    if (i == -1) {
                        parentForAccessibility = viewTreeObserverOnGlobalLayoutListenerC0429lj2.getParentForAccessibility();
                        c0931z3 = null;
                        if (parentForAccessibility instanceof View) {
                            view = (View) parentForAccessibility;
                        } else {
                            view = null;
                        }
                        c0931z2.f42727b = -1;
                        accessibilityNodeInfoObtain.setParent(view);
                    } else {
                        c0931z3 = null;
                        h38VarM4373l = h38Var4.m4373l();
                        if (h38VarM4373l != null) {
                            numValueOf = Integer.valueOf(h38VarM4373l.f12126f);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            sy3.m9966c("semanticsNode " + i + " has null parent");
                            fr2.m3617p();
                            return null;
                        }
                        iIntValue = numValueOf.intValue();
                        if (iIntValue == viewTreeObserverOnGlobalLayoutListenerC0429lj2.getSemanticsOwner().m6008a().f12126f) {
                            iIntValue = -1;
                        }
                        c0931z2.f42727b = iIntValue;
                        accessibilityNodeInfoObtain.setParent(viewTreeObserverOnGlobalLayoutListenerC0429lj2, iIntValue);
                    }
                    c0931z2.f42728c = i;
                    accessibilityNodeInfoObtain.setSource(viewTreeObserverOnGlobalLayoutListenerC0429lj2, i);
                    accessibilityNodeInfoObtain.setBoundsInScreen(viewOnAttachStateChangeListenerC0689sj2.m9852f(j38Var2));
                    ae5Var = viewOnAttachStateChangeListenerC0689sj2.f32403R;
                    jf8Var = viewOnAttachStateChangeListenerC0689sj2.f32386A;
                    resources = viewTreeObserverOnGlobalLayoutListenerC0429lj2.getContext().getResources();
                    c0931z2.m12862g("android.view.View");
                    c38Var = h38Var4.f12124d;
                    xe5Var = c38Var.f3627i;
                    if (xe5Var.m12112c(l38.f19058G)) {
                        c0931z2.m12862g("android.widget.EditText");
                    }
                    if (xe5Var.m12112c(l38.f19054C)) {
                        c0931z2.m12862g("android.widget.TextView");
                    }
                    objM12116g = xe5Var.m12116g(l38.f19096z);
                    if (objM12116g == null) {
                        objM12116g = c0931z3;
                    }
                    tr7Var = (tr7) objM12116g;
                    if (tr7Var != null) {
                        b2 = tr7Var.f34579a;
                        if (h38Var4.m4375n()) {
                            jf8Var2 = jf8Var;
                            b3 = 4;
                            be5Var = be5Var4;
                            if (h38Var4.m4371i((4 & 1) != 0 ? !h38Var4.f12122b : false, (4 & 2) == 0).isEmpty()) {
                            }
                        } else {
                            jf8Var2 = jf8Var;
                            b3 = 4;
                            be5Var = be5Var4;
                        }
                        if (b2 == b3) {
                            accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                        } else if (b2 == 2) {
                            accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                        } else {
                            strM1331E = bv4.m1331E(b2);
                            if (b2 == 5 || kg3.m6271F(h38Var4) || c38Var.f3629k) {
                                c0931z2.m12862g(strM1331E);
                            }
                        }
                    } else {
                        be5Var = be5Var4;
                        jf8Var2 = jf8Var;
                    }
                    accessibilityNodeInfoObtain.setPackageName(viewTreeObserverOnGlobalLayoutListenerC0429lj2.getContext().getPackageName());
                    accessibilityNodeInfoObtain.setImportantForAccessibility(C0860x5.m11835D(h38Var4));
                    if (i2 >= 34) {
                        zM5484k = AbstractC0337j2.m5484k(accessibilityManager);
                    } else {
                        zM5484k = true;
                    }
                    listM4371i = h38Var4.m4371i((4 & 1) != 0 ? !h38Var4.f12122b : false, (4 & 2) == 0);
                    size = listM4371i.size();
                    z = zM5484k;
                    i3 = 0;
                    i4 = 0;
                    while (i4 < size) {
                        List list5 = listM4371i;
                        h38Var2 = (h38) listM4371i.get(i4);
                        int i40 = size;
                        n04VarM9860n = viewOnAttachStateChangeListenerC0689sj2.m9860n();
                        int i41 = i4;
                        i39 = h38Var2.f12126f;
                        if (n04VarM9860n.m7395a(i39)) {
                            abstractC0179er = viewTreeObserverOnGlobalLayoutListenerC0429lj2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(h38Var2.f12123c);
                            if (i39 == -1) {
                                if (abstractC0179er != null) {
                                    accessibilityNodeInfoObtain.addChild(abstractC0179er);
                                } else {
                                    j38Var = (j38) viewOnAttachStateChangeListenerC0689sj2.m9860n().m7396b(i39);
                                    if (j38Var != null || (h38Var3 = j38Var.f15647a) == null) {
                                        zM12812k2 = false;
                                    } else {
                                        Object objM12116g22 = h38Var3.m4372k().f3627i.m12116g(l38.f19085o);
                                        if (objM12116g22 == null) {
                                            objM12116g22 = c0931z3;
                                        }
                                        zM12812k2 = z14.m12812k(objM12116g22, Boolean.TRUE);
                                    }
                                    if (z || !zM12812k2) {
                                        accessibilityNodeInfoObtain.addChild(viewTreeObserverOnGlobalLayoutListenerC0429lj2, i39);
                                    }
                                }
                                ae5Var.m264f(i39, i3);
                                i3++;
                            }
                        }
                        i4 = i41 + 1;
                        size = i40;
                        listM4371i = list5;
                    }
                    i5 = viewOnAttachStateChangeListenerC0689sj2.f32414s;
                    accessibilityNodeInfo = c0931z2.f42726a;
                    if (i == i5) {
                        accessibilityNodeInfo.setAccessibilityFocused(true);
                        c0931z2.m12857a(C0746u2.f34981d);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        c0931z2.m12857a(C0746u2.f34980c);
                    }
                    c0699stM6266A = kg3.m6266A(h38Var4);
                    if (c0699stM6266A != null) {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj2.getFontFamilyResolver();
                        density = viewTreeObserverOnGlobalLayoutListenerC0429lj2.getDensity();
                        j05Var = viewOnAttachStateChangeListenerC0689sj2.f32399N;
                        String str4 = c0699stM6266A.f32825j;
                        list4 = c0699stM6266A.f32824i;
                        spannableString = new SpannableString(str4);
                        arrayList4 = c0699stM6266A.f32826k;
                        if (arrayList4 != null) {
                            size12 = arrayList4.size();
                            i33 = 0;
                            while (i33 < size12) {
                                int i42 = size12;
                                C0662rt c0662rt5 = (C0662rt) arrayList4.get(i33);
                                ArrayList arrayList7 = arrayList4;
                                ff8 ff8Var = (ff8) c0662rt5.f31100a;
                                int i43 = i33;
                                i34 = c0662rt5.f31101b;
                                i35 = c0662rt5.f31102c;
                                tr7 tr7Var4 = tr7Var;
                                c38 c38Var6 = c38Var;
                                jMo2154b = ff8Var.f9316a.mo2154b();
                                AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                                C0931z2 c0931z7 = c0931z2;
                                long j2 = ff8Var.f9317b;
                                p13Var = ff8Var.f9318c;
                                j13Var = ff8Var.f9319d;
                                ew8Var = ff8Var.f9325j;
                                bt4 bt4Var = ff8Var.f9326k;
                                C0699st c0699st = c0699stM6266A;
                                AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo;
                                j = ff8Var.f9327l;
                                ms8Var = ff8Var.f9328m;
                                dw8Var = ff8Var.f9316a;
                                jMo2154b2 = dw8Var.mo2154b();
                                int i44 = bc1.f2456j;
                                if (ua9.m10669a(jMo2154b, jMo2154b2)) {
                                    uc1Var = dw8Var;
                                } else if (jMo2154b != 16) {
                                    uc1Var = new uc1(jMo2154b);
                                } else {
                                    uc1Var = cw8.f5219a;
                                }
                                cp4.m2012S(spannableString, uc1Var.mo2154b(), i34, i35);
                                spannableString3 = spannableString;
                                cp4.m2013T(spannableString3, j2, density, i34, i35);
                                if (p13Var == null) {
                                    if (j13Var != null) {
                                        p13Var2 = p13.f26601m;
                                    } else {
                                        i36 = 33;
                                    }
                                    if (ms8Var != null) {
                                        i37 = ms8Var.f22730a;
                                        if ((i37 | 1) == i37) {
                                            spannableString3.setSpan(new UnderlineSpan(), i34, i35, i36);
                                        }
                                        if ((i37 | 2) == i37) {
                                            spannableString3.setSpan(new StrikethroughSpan(), i34, i35, i36);
                                        }
                                    }
                                    if (ew8Var != null) {
                                        spannableString3.setSpan(new ScaleXSpan(ew8Var.f8506a), i34, i35, i36);
                                    }
                                    cp4.m2014U(spannableString3, bt4Var, i34, i35);
                                    if (j != 16) {
                                        spannableString3.setSpan(new BackgroundColorSpan(jo7.m5793P(j)), i34, i35, i36);
                                    }
                                    i33 = i43 + 1;
                                    spannableString = spannableString3;
                                    size12 = i42;
                                    arrayList4 = arrayList7;
                                    c38Var = c38Var6;
                                    tr7Var = tr7Var4;
                                    c0931z2 = c0931z7;
                                    accessibilityNodeInfoObtain = accessibilityNodeInfo3;
                                    accessibilityNodeInfo = accessibilityNodeInfo4;
                                    c0699stM6266A = c0699st;
                                } else {
                                    p13Var2 = p13Var;
                                }
                                if (j13Var != null) {
                                    i38 = j13Var.f15492a;
                                } else {
                                    i38 = 0;
                                }
                                StyleSpan styleSpan = new StyleSpan(C0863x8.m11931F(p13Var2, i38));
                                i36 = 33;
                                spannableString3.setSpan(styleSpan, i34, i35, 33);
                                if (ms8Var != null) {
                                    i37 = ms8Var.f22730a;
                                    if ((i37 | 1) == i37) {
                                        spannableString3.setSpan(new UnderlineSpan(), i34, i35, i36);
                                    }
                                    if ((i37 | 2) == i37) {
                                        spannableString3.setSpan(new StrikethroughSpan(), i34, i35, i36);
                                    }
                                }
                                if (ew8Var != null) {
                                    spannableString3.setSpan(new ScaleXSpan(ew8Var.f8506a), i34, i35, i36);
                                }
                                cp4.m2014U(spannableString3, bt4Var, i34, i35);
                                if (j != 16) {
                                    spannableString3.setSpan(new BackgroundColorSpan(jo7.m5793P(j)), i34, i35, i36);
                                }
                                i33 = i43 + 1;
                                spannableString = spannableString3;
                                size12 = i42;
                                arrayList4 = arrayList7;
                                c38Var = c38Var6;
                                tr7Var = tr7Var4;
                                c0931z2 = c0931z7;
                                accessibilityNodeInfoObtain = accessibilityNodeInfo3;
                                accessibilityNodeInfo = accessibilityNodeInfo4;
                                c0699stM6266A = c0699st;
                            }
                        }
                        C0699st c0699st2 = c0699stM6266A;
                        AccessibilityNodeInfo accessibilityNodeInfo5 = accessibilityNodeInfo;
                        tr7Var2 = tr7Var;
                        c38Var2 = c38Var;
                        accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                        c0931z4 = c0931z2;
                        spannableString2 = spannableString;
                        int length = str4.length();
                        arrayList5 = wn2.f38991i;
                        if (list4 != null) {
                            arrayList6 = new ArrayList(list4.size());
                            size11 = list4.size();
                            while (i32 < size11) {
                                Object obj2 = list4.get(i32);
                                c0662rt4 = (C0662rt) obj2;
                                if (!(c0662rt4.f31100a instanceof bj9) && AbstractC0736tt.m10365b(0, length, c0662rt4.f31101b, c0662rt4.f31102c)) {
                                    arrayList6.add(obj2);
                                }
                            }
                        } else {
                            arrayList6 = arrayList5;
                        }
                        size7 = arrayList6.size();
                        while (i24 < size7) {
                            C0662rt c0662rt6 = (C0662rt) arrayList6.get(i24);
                            bj9Var = (bj9) c0662rt6.f31100a;
                            i30 = c0662rt6.f31101b;
                            i31 = c0662rt6.f31102c;
                            if (bj9Var instanceof bj9) {
                                fr2.m3615n();
                                return c0931z3;
                            }
                            spannableString2.setSpan(new TtsSpan.VerbatimBuilder(bj9Var.f2769a).build(), i30, i31, 33);
                        }
                        int length2 = str4.length();
                        if (list4 != null) {
                            arrayList5 = new ArrayList(list4.size());
                            size10 = list4.size();
                            while (i29 < size10) {
                                Object obj3 = list4.get(i29);
                                c0662rt3 = (C0662rt) obj3;
                                if (!(c0662rt3.f31100a instanceof wd9) && AbstractC0736tt.m10365b(0, length2, c0662rt3.f31101b, c0662rt3.f31102c)) {
                                    arrayList5.add(obj3);
                                }
                            }
                        }
                        size8 = arrayList5.size();
                        while (i25 < size8) {
                            C0662rt c0662rt7 = (C0662rt) arrayList5.get(i25);
                            wd9Var = (wd9) c0662rt7.f31100a;
                            int i45 = c0662rt7.f31101b;
                            int i46 = c0662rt7.f31102c;
                            weakHashMap3 = (WeakHashMap) j05Var.f15462j;
                            uRLSpan2 = weakHashMap3.get(wd9Var);
                            if (uRLSpan2 == null) {
                                uRLSpan2 = new URLSpan(wd9Var.f38601a);
                                weakHashMap3.put(wd9Var, uRLSpan2);
                            }
                            spannableString2.setSpan((URLSpan) uRLSpan2, i45, i46, 33);
                        }
                        listM9920a = c0699st2.m9920a(str4.length());
                        size9 = listM9920a.size();
                        while (i26 < size9) {
                            c0662rt = (C0662rt) listM9920a.get(i26);
                            i27 = c0662rt.f31101b;
                            obj = c0662rt.f31100a;
                            i28 = c0662rt.f31102c;
                            if (i27 != i28) {
                                uo4Var = (uo4) obj;
                                if (uo4Var instanceof to4) {
                                    obj.getClass();
                                    to4Var = (to4) obj;
                                    c0662rt2 = new C0662rt(i27, i28, to4Var);
                                    weakHashMap2 = (WeakHashMap) j05Var.f15463k;
                                    uRLSpan = weakHashMap2.get(c0662rt2);
                                    if (uRLSpan == null) {
                                        uRLSpan = new URLSpan(to4Var.f34441a);
                                        weakHashMap2.put(c0662rt2, uRLSpan);
                                    }
                                    spannableString2.setSpan((URLSpan) uRLSpan, i27, i28, 33);
                                } else {
                                    weakHashMap = (WeakHashMap) j05Var.f15464l;
                                    th1Var = weakHashMap.get(c0662rt);
                                    if (th1Var == null) {
                                        th1Var = new th1(uo4Var);
                                        weakHashMap.put(c0662rt, th1Var);
                                    }
                                    spannableString2.setSpan((ClickableSpan) th1Var, i27, i28, 33);
                                }
                            }
                        }
                        r1 = accessibilityNodeInfo5;
                        r0 = (SpannableString) ViewOnAttachStateChangeListenerC0689sj.m9837K(spannableString2);
                    } else {
                        ae5Var = ae5Var;
                        tr7Var2 = tr7Var;
                        c38Var2 = c38Var;
                        accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                        c0931z4 = c0931z2;
                        r0 = c0931z3;
                        r1 = accessibilityNodeInfo;
                    }
                    r1.setText(r0);
                    n38Var = l38.f19066O;
                    if (xe5Var.m12112c(n38Var)) {
                        AccessibilityNodeInfo accessibilityNodeInfo6 = accessibilityNodeInfo2;
                        accessibilityNodeInfo6.setContentInvalid(true);
                        objM12116g20 = xe5Var.m12116g(n38Var);
                        if (objM12116g20 == null) {
                            objM12116g20 = c0931z3;
                        }
                        accessibilityNodeInfo6.setError((CharSequence) objM12116g20);
                        r2 = accessibilityNodeInfo6;
                    } else {
                        r2 = accessibilityNodeInfo2;
                    }
                    strM6303z = kg3.m6303z(h38Var4, resources);
                    if (Build.VERSION.SDK_INT >= 30) {
                        AbstractC0783v2.m10936j(r1, strM6303z);
                    } else {
                        r1.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strM6303z);
                    }
                    r2.setCheckable(kg3.m6302y(h38Var4));
                    objM12116g2 = xe5Var.m12116g(l38.f19063L);
                    if (objM12116g2 == null) {
                        objM12116g2 = c0931z3;
                    }
                    vz8Var = (vz8) objM12116g2;
                    if (vz8Var != null) {
                        if (vz8Var == vz8.f37858i) {
                            r1.setChecked(true);
                        } else if (vz8Var == vz8.f37859j) {
                            r1.setChecked(false);
                        }
                    }
                    objM12116g3 = xe5Var.m12116g(l38.f19062K);
                    if (objM12116g3 == null) {
                        objM12116g3 = c0931z3;
                    }
                    bool = (Boolean) objM12116g3;
                    if (bool != null) {
                        zBooleanValue2 = bool.booleanValue();
                        tr7Var3 = tr7Var2;
                        if (tr7Var2 == null) {
                            i6 = 4;
                        } else {
                            i6 = 4;
                            if (tr7Var3.f34579a == 4) {
                                r2.setSelected(zBooleanValue2);
                            }
                        }
                        r1.setChecked(zBooleanValue2);
                    } else {
                        tr7Var3 = tr7Var2;
                        i6 = 4;
                    }
                    c38Var3 = c38Var2;
                    if (c38Var3.f3629k || h38Var4.m4371i((4 & 1) != 0 ? !h38Var4.f12122b : false, (4 & 2) == 0).isEmpty()) {
                        objM12116g4 = xe5Var.m12116g(l38.f19071a);
                        if (objM12116g4 == null) {
                            objM12116g4 = c0931z3;
                        }
                        list = (List) objM12116g4;
                        if (list != null) {
                            r3 = (String) xb1.m12060k0(list);
                        } else {
                            r3 = c0931z3;
                        }
                        r2.setContentDescription(r3);
                    }
                    objM12116g5 = xe5Var.m12116g(l38.f19052A);
                    if (objM12116g5 == null) {
                        objM12116g5 = c0931z3;
                    }
                    str = (String) objM12116g5;
                    if (str != null) {
                        h38VarM4373l4 = h38Var4;
                        while (true) {
                            if (h38VarM4373l4 != null) {
                                zBooleanValue = false;
                                break;
                            }
                            c38Var5 = h38VarM4373l4.f12124d;
                            n38Var5 = C0823w5.f38217l;
                            if (c38Var5.f3627i.m12112c(n38Var5)) {
                                zBooleanValue = ((Boolean) c38Var5.m1517f(n38Var5)).booleanValue();
                                break;
                            }
                            h38VarM4373l4 = h38VarM4373l4.m4373l();
                        }
                        if (zBooleanValue) {
                            r2.setViewIdResourceName(str);
                        }
                    }
                    objM12116g6 = xe5Var.m12116g(l38.f19078h);
                    if (objM12116g6 == null) {
                        objM12116g6 = c0931z3;
                    }
                    if (((dc9) objM12116g6) == null) {
                        c0931z5 = c0931z4;
                    } else if (Build.VERSION.SDK_INT >= 28) {
                        r1.setHeading(true);
                        c0931z5 = c0931z4;
                    } else {
                        c0931z5 = c0931z4;
                        c0931z5.m12861f(2, true);
                    }
                    objM12116g7 = xe5Var.m12116g(l38.f19079i);
                    if (objM12116g7 == null) {
                        objM12116g7 = c0931z3;
                    }
                    if (((dc9) objM12116g7) != null) {
                        if (Build.VERSION.SDK_INT >= 29) {
                            r2.setTextEntryKey(true);
                        } else {
                            c0931z5.m12861f(8, true);
                        }
                    }
                    i7 = i;
                    if (i7 != -1) {
                        iM262d3 = ae5Var.m262d(h38Var4.f12126f);
                        if (iM262d3 != -1) {
                            r2.setDrawingOrder(iM262d3);
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    r2.setPassword(xe5Var.m12112c(l38.f19065N));
                    objM12116g8 = xe5Var.m12116g(l38.f19068Q);
                    if (objM12116g8 == null) {
                        objM12116g8 = c0931z3;
                    }
                    bool2 = Boolean.TRUE;
                    r2.setEditable(z14.m12812k(objM12116g8, bool2));
                    objM12116g9 = xe5Var.m12116g(l38.f19069R);
                    if (objM12116g9 == null) {
                        objM12116g9 = c0931z3;
                    }
                    num = (Integer) objM12116g9;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    r2.setMaxTextLength(iIntValue2);
                    r2.setEnabled(kg3.m6297t(h38Var4));
                    n38Var2 = l38.f19082l;
                    r2.setFocusable(xe5Var.m12112c(n38Var2));
                    if (r2.isFocusable()) {
                        r2.setFocused(((Boolean) c38Var3.m1517f(n38Var2)).booleanValue());
                        if (r2.isFocused()) {
                            r1.addAction(2);
                            ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj3 = viewOnAttachStateChangeListenerC0689sj2;
                            viewOnAttachStateChangeListenerC0689sj3.f32415t = i7;
                            viewOnAttachStateChangeListenerC0689sj = viewOnAttachStateChangeListenerC0689sj3;
                        } else {
                            r13 = viewOnAttachStateChangeListenerC0689sj2;
                            r1.addAction(1);
                        }
                        r1.setVisibleToUser(!C0860x5.m11834C(h38Var4));
                        if (h38Var4.m4375n()) {
                            h38VarM4373l2 = h38Var4.m4373l();
                            h38VarM4373l2.getClass();
                        } else {
                            h38VarM4373l2 = h38Var4;
                        }
                        if (h38VarM4373l2.m4374m().m10736j()) {
                            r1.setVisibleToUser(false);
                        }
                        objM12116g10 = xe5Var.m12116g(l38.f19081k);
                        if (objM12116g10 == null) {
                            objM12116g10 = c0931z3;
                        }
                        mr4Var = (mr4) objM12116g10;
                        if (mr4Var != null) {
                            z4 = mr4Var.f22667a;
                            if (z4 || !z4) {
                                i23 = 1;
                            } else {
                                i23 = 2;
                            }
                            r2.setLiveRegion(i23);
                        }
                        r1.setClickable(false);
                        c0191f2 = (C0191f2) jt4.m5863k(c38Var3, b38.f2016b);
                        if (c0191f2 != null) {
                            boolean zM12812k4 = z14.m12812k(jt4.m5863k(c38Var3, l38.f19062K), bool2);
                            if (tr7Var3 == null && ((b = tr7Var3.f34579a) == 4 || b == 3)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2 || (z2 && !zM12812k4)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            r1.setClickable(z3);
                            if (kg3.m6297t(h38Var4) && r2.isClickable()) {
                                c0931z5.m12857a(new C0746u2(16, c0191f2.f8731a));
                            }
                        }
                        r1.setLongClickable(false);
                        c0191f3 = (C0191f2) jt4.m5863k(c38Var3, b38.f2017c);
                        if (c0191f3 != null) {
                            r1.setLongClickable(true);
                            if (kg3.m6297t(h38Var4)) {
                                c0931z5.m12857a(new C0746u2(32, c0191f3.f8731a));
                            }
                        }
                        c0191f4 = (C0191f2) jt4.m5863k(c38Var3, b38.f2031q);
                        if (c0191f4 != null) {
                            c0931z5.m12857a(new C0746u2(16384, c0191f4.f8731a));
                        }
                        if (kg3.m6297t(h38Var4)) {
                            c0191f10 = (C0191f2) jt4.m5863k(c38Var3, b38.f2025k);
                            if (c0191f10 != null) {
                                c0931z5.m12857a(new C0746u2(2097152, c0191f10.f8731a));
                            }
                            c0191f11 = (C0191f2) jt4.m5863k(c38Var3, b38.f2030p);
                            if (c0191f11 != null) {
                                c0931z5.m12857a(new C0746u2(android.R.id.accessibilityActionImeEnter, c0191f11.f8731a));
                            }
                            c0191f12 = (C0191f2) jt4.m5863k(c38Var3, b38.f2032r);
                            if (c0191f12 != null) {
                                c0931z5.m12857a(new C0746u2(65536, c0191f12.f8731a));
                            }
                            c0191f13 = (C0191f2) jt4.m5863k(c38Var3, b38.f2033s);
                            if (c0191f13 != null && r2.isFocused()) {
                                primaryClipDescription = ((d65) viewTreeObserverOnGlobalLayoutListenerC0429lj2.getClipboardManager()).m2256k().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    c0931z5.m12857a(new C0746u2(32768, c0191f13.f8731a));
                                }
                            }
                        }
                        strM9838o = ViewOnAttachStateChangeListenerC0689sj.m9838o(h38Var4);
                        if (strM9838o != null && strM9838o.length() != 0) {
                            r2.setTextSelection(r13.m9859m(h38Var4), r13.m9858l(h38Var4));
                            c0191f9 = (C0191f2) jt4.m5863k(c38Var3, b38.f2024j);
                            if (c0191f9 != null) {
                                r5 = c0191f9.f8731a;
                            } else {
                                r5 = c0931z3;
                            }
                            c0931z5.m12857a(new C0746u2(131072, r5));
                            r1.addAction(256);
                            r1.addAction(512);
                            r1.setMovementGranularities(11);
                            list3 = (List) jt4.m5863k(c38Var3, l38.f19071a);
                            if ((list3 != null || list3.isEmpty()) && xe5Var.m12112c(b38.f2015a) && (!xe5Var.m12112c(l38.f19058G) || z14.m12812k(jt4.m5863k(c38Var3, n38Var2), bool2))) {
                                M10252u = te4Var2.m10252u();
                                while (true) {
                                    if (M10252u == 0) {
                                        M10252u = c0931z3;
                                        break;
                                    }
                                    c38VarM10254w2 = M10252u.m10254w();
                                    if (c38VarM10254w2 == null && c38VarM10254w2.f3629k) {
                                        if (c38VarM10254w2.f3627i.m12112c(l38.f19058G)) {
                                            break;
                                        }
                                    }
                                    M10252u = M10252u.m10252u();
                                }
                                if (M10252u == 0) {
                                    r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                                } else {
                                    c38VarM10254w = M10252u.m10254w();
                                    if (c38VarM10254w != null) {
                                        objM12116g19 = c38VarM10254w.f3627i.m12116g(l38.f19082l);
                                        if (objM12116g19 == null) {
                                            objM12116g19 = c0931z3;
                                        }
                                        zM12812k = z14.m12812k(objM12116g19, Boolean.TRUE);
                                    } else {
                                        zM12812k = false;
                                    }
                                    if (zM12812k) {
                                        r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceM12860e = c0931z5.m12860e();
                        if (charSequenceM12860e != null && charSequenceM12860e.length() != 0 && xe5Var.m12112c(b38.f2015a)) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (xe5Var.m12112c(l38.f19052A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (xe5Var.m12112c(l38.f19070S)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        r2.setAvailableExtraData(arrayList);
                        da7Var = (da7) jt4.m5863k(c38Var3, l38.f19073c);
                        if (da7Var != null) {
                            f = da7Var.f5781a;
                            fb1Var = da7Var.f5782b;
                            n38Var4 = b38.f2023i;
                            if (xe5Var.m12112c(n38Var4)) {
                                c0931z5.m12862g("android.widget.SeekBar");
                            } else {
                                c0931z5.m12862g("android.widget.ProgressBar");
                            }
                            if (da7Var != da7.f5780d) {
                                r2.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, fb1Var.f9141a, fb1Var.f9142b, f));
                            }
                            if (xe5Var.m12112c(n38Var4) && kg3.m6297t(h38Var4)) {
                                f2 = fb1Var.f9142b;
                                f3 = fb1Var.f9141a;
                                if (f2 < f3) {
                                    f2 = f3;
                                }
                                if (f < f2) {
                                    c0931z5.m12857a(C0746u2.f34982e);
                                }
                                f4 = fb1Var.f9142b;
                                if (f3 > f4) {
                                    f3 = f4;
                                }
                                if (f > f3) {
                                    c0931z5.m12857a(C0746u2.f34983f);
                                }
                            }
                        }
                        if (kg3.m6297t(h38Var4) && (c0191f8 = (C0191f2) jt4.m5863k(c38Var3, b38.f2023i)) != null) {
                            c0931z5.m12857a(new C0746u2(android.R.id.accessibilityActionSetProgress, c0191f8.f8731a));
                        }
                        e65.m2779L(c0931z5, h38Var4);
                        objM12116g11 = h38Var4.m4372k().f3627i.m12116g(l38.f19077g);
                        if (objM12116g11 == null) {
                            objM12116g11 = c0931z3;
                        }
                        if (objM12116g11 == null) {
                            h38VarM4373l3 = h38Var4.m4373l();
                            if (h38VarM4373l3 != null) {
                                objM12116g16 = h38VarM4373l3.m4372k().f3627i.m12116g(l38.f19075e);
                                if (objM12116g16 == null) {
                                    objM12116g16 = c0931z3;
                                }
                                if (objM12116g16 != null) {
                                    objM12116g17 = h38VarM4373l3.m4372k().f3627i.m12116g(l38.f19076f);
                                    if (objM12116g17 == null) {
                                        objM12116g17 = c0931z3;
                                    }
                                    ub1Var = (ub1) objM12116g17;
                                    if (ub1Var != null || (ub1Var.f35376a >= 0 && ub1Var.f35377b >= 0)) {
                                        if (h38Var4.m4372k().f3627i.m12112c(l38.f19062K)) {
                                            arrayList3 = new ArrayList();
                                            listM4371i2 = h38VarM4373l3.m4371i((4 & 1) != 0 ? !h38VarM4373l3.f12122b : false, (4 & 2) == 0);
                                            size6 = listM4371i2.size();
                                            i20 = 0;
                                            while (i19 < size6) {
                                                h38Var = (h38) listM4371i2.get(i19);
                                                if (h38Var.m4372k().f3627i.m12112c(l38.f19062K)) {
                                                    arrayList3.add(h38Var);
                                                    if (h38Var.f12123c.m10253v() < h38Var4.f12123c.m10253v()) {
                                                        i20++;
                                                    }
                                                }
                                            }
                                            if (!arrayList3.isEmpty()) {
                                                zM2789m = e65.m2789m(arrayList3);
                                                if (zM2789m) {
                                                    i21 = 0;
                                                } else {
                                                    i21 = i20;
                                                }
                                                if (zM2789m) {
                                                    i22 = i20;
                                                } else {
                                                    i22 = 0;
                                                }
                                                objM12116g18 = h38Var4.m4372k().f3627i.m12116g(l38.f19062K);
                                                if (objM12116g18 == null) {
                                                    objM12116g18 = Boolean.FALSE;
                                                }
                                                r1.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i21, 1, i22, 1, false, ((Boolean) objM12116g18).booleanValue()));
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            px7.m8567c();
                        }
                        ux7Var = (ux7) jt4.m5863k(c38Var3, l38.f19092v);
                        C0191f2 c0191f14 = (C0191f2) jt4.m5863k(c38Var3, b38.f2018d);
                        if (ux7Var != null && c0191f14 != null) {
                            objM12116g14 = h38Var4.m4372k().f3627i.m12116g(l38.f19076f);
                            if (objM12116g14 == null) {
                                objM12116g14 = c0931z3;
                            }
                            if (objM12116g14 == null) {
                                objM12116g15 = h38Var4.m4372k().f3627i.m12116g(l38.f19075e);
                                if (objM12116g15 == null) {
                                    objM12116g15 = c0931z3;
                                }
                                if (objM12116g15 == null) {
                                    c0931z5.m12862g("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) ux7Var.f36262b.mo240b()).floatValue() > 0.0f) {
                                r1.setScrollable(true);
                            }
                            if (kg3.m6297t(h38Var4)) {
                                zM9841u = ViewOnAttachStateChangeListenerC0689sj.m9841u(ux7Var);
                                ce4Var = ce4.f4131j;
                                if (zM9841u) {
                                    c0931z5.m12857a(C0746u2.f34982e);
                                    te4Var = te4Var2;
                                    if (te4Var.f33822H == ce4Var) {
                                        c0746u3 = C0746u2.f34985h;
                                    } else {
                                        c0746u3 = C0746u2.f34987j;
                                    }
                                    c0931z5.m12857a(c0746u3);
                                } else {
                                    te4Var = te4Var2;
                                }
                                if (ViewOnAttachStateChangeListenerC0689sj.m9840t(ux7Var)) {
                                    c0931z5.m12857a(C0746u2.f34983f);
                                    if (te4Var.f33822H == ce4Var) {
                                        c0746u2 = C0746u2.f34987j;
                                    } else {
                                        c0746u2 = C0746u2.f34985h;
                                    }
                                    c0931z5.m12857a(c0746u2);
                                }
                            }
                        }
                        ux7Var2 = (ux7) jt4.m5863k(c38Var3, l38.f19093w);
                        if (ux7Var2 != null && c0191f14 != null) {
                            objM12116g12 = h38Var4.m4372k().f3627i.m12116g(l38.f19076f);
                            if (objM12116g12 == null) {
                                objM12116g12 = c0931z3;
                            }
                            if (objM12116g12 == null) {
                                objM12116g13 = h38Var4.m4372k().f3627i.m12116g(l38.f19075e);
                                if (objM12116g13 == null) {
                                    objM12116g13 = c0931z3;
                                }
                                if (objM12116g13 == null) {
                                    c0931z5.m12862g("android.widget.ScrollView");
                                }
                            }
                            if (((Number) ux7Var2.f36262b.mo240b()).floatValue() > 0.0f) {
                                r1.setScrollable(true);
                            }
                            if (kg3.m6297t(h38Var4)) {
                                if (ViewOnAttachStateChangeListenerC0689sj.m9841u(ux7Var2)) {
                                    c0931z5.m12857a(C0746u2.f34982e);
                                    c0931z5.m12857a(C0746u2.f34986i);
                                }
                                if (ViewOnAttachStateChangeListenerC0689sj.m9840t(ux7Var2)) {
                                    c0931z5.m12857a(C0746u2.f34983f);
                                    c0931z5.m12857a(C0746u2.f34984g);
                                }
                            }
                        }
                        i8 = Build.VERSION.SDK_INT;
                        if (i8 >= 29) {
                            kf2.m6227g(c0931z5, h38Var4);
                        }
                        charSequence = (CharSequence) jt4.m5863k(c38Var3, l38.f19074d);
                        if (i8 >= 28) {
                            r1.setPaneTitle(charSequence);
                        } else {
                            r1.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                        }
                        if (kg3.m6297t(h38Var4)) {
                            c38Var4 = c38Var3;
                        } else {
                            c0191f5 = (C0191f2) jt4.m5863k(c38Var3, b38.f2034t);
                            if (c0191f5 != null) {
                                c0931z5.m12857a(new C0746u2(262144, c0191f5.f8731a));
                            }
                            c0191f6 = (C0191f2) jt4.m5863k(c38Var3, b38.f2035u);
                            if (c0191f6 != null) {
                                c0931z5.m12857a(new C0746u2(524288, c0191f6.f8731a));
                            }
                            c0191f7 = (C0191f2) jt4.m5863k(c38Var3, b38.f2036v);
                            if (c0191f7 != null) {
                                c0931z5.m12857a(new C0746u2(1048576, c0191f7.f8731a));
                            }
                            n38Var3 = b38.f2038x;
                            if (xe5Var.m12112c(n38Var3)) {
                                list2 = (List) c38Var3.m1517f(n38Var3);
                                size2 = list2.size();
                                be5Var2 = be5Var;
                                i9 = be5Var2.f2555b;
                                if (size2 < i9) {
                                    fr2.m3619r(tc5.m10168k(i9, "Can't have more than ", " custom actions for one widget"));
                                    return c0931z3;
                                }
                                i10 = 0;
                                jf8Var3 = new jf8(0);
                                le5VarM535a = ap5.m535a();
                                jf8Var4 = jf8Var2;
                                if (jf8Var4.f16167i) {
                                    j15.m5456l(jf8Var4);
                                }
                                if (j15.m5451g(jf8Var4.f16170l, i7, jf8Var4.f16168j) >= 0) {
                                    le5Var = (le5) j15.m5455k(jf8Var4, i7);
                                    be5Var3 = new be5();
                                    iArr = be5Var2.f2554a;
                                    while (i10 < i12) {
                                        be5Var3.m1122a(iArr[i10]);
                                        i10++;
                                    }
                                    arrayList2 = new ArrayList();
                                    size4 = list2.size();
                                    i13 = 0;
                                    while (i13 < size4) {
                                        int i47 = size4;
                                        iu1Var = (iu1) list2.get(i13);
                                        le5Var.getClass();
                                        int i48 = i13;
                                        str3 = iu1Var.f15216a;
                                        if (le5Var.m6779d(str3) >= 0) {
                                            iM6780e = le5Var.m6780e(str3);
                                            jf8Var3.m5693d(iM6780e, str3);
                                            le5VarM535a.m6783h(iM6780e, str3);
                                            iArr2 = be5Var3.f2554a;
                                            i15 = be5Var3.f2555b;
                                            i16 = 0;
                                            while (true) {
                                                if (i16 < i15) {
                                                    i17 = -1;
                                                    break;
                                                }
                                                i18 = i16;
                                                if (iM6780e == iArr2[i18]) {
                                                    i17 = i18;
                                                    break;
                                                }
                                                i16 = i18 + 1;
                                            }
                                            if (i17 >= 0) {
                                                be5Var3.m1126e(i17);
                                            }
                                            c0931z5.m12857a(new C0746u2(iM6780e, str3));
                                        } else {
                                            arrayList2.add(iu1Var);
                                        }
                                        i13 = i48 + 1;
                                        size4 = i47;
                                        le5Var = le5Var;
                                        c38Var3 = c38Var3;
                                    }
                                    c38Var4 = c38Var3;
                                    size5 = arrayList2.size();
                                    while (i14 < size5) {
                                        iu1 iu1Var2 = (iu1) arrayList2.get(i14);
                                        int iM1124c = be5Var3.m1124c(i14);
                                        String str5 = iu1Var2.f15216a;
                                        jf8Var3.m5693d(iM1124c, str5);
                                        le5VarM535a.m6783h(iM1124c, str5);
                                        c0931z5.m12857a(new C0746u2(iM1124c, str5));
                                    }
                                } else {
                                    c38Var4 = c38Var3;
                                    size3 = list2.size();
                                    while (i11 < size3) {
                                        iu1 iu1Var3 = (iu1) list2.get(i11);
                                        int iM1124c2 = be5Var2.m1124c(i11);
                                        String str6 = iu1Var3.f15216a;
                                        jf8Var3.m5693d(iM1124c2, str6);
                                        le5VarM535a.m6783h(iM1124c2, str6);
                                        c0931z5.m12857a(new C0746u2(iM1124c2, str6));
                                    }
                                }
                                r13.f32421z.m5693d(i7, jf8Var3);
                                jf8Var4.m5693d(i7, le5VarM535a);
                            } else {
                                c38Var4 = c38Var3;
                            }
                        }
                        zM6269D = kg3.m6269D(h38Var4, resources);
                        if (Build.VERSION.SDK_INT >= 28) {
                            r1.setScreenReaderFocusable(zM6269D);
                        } else {
                            c0931z5.m12861f(1, zM6269D);
                        }
                        iM262d = r13.f32395J.m262d(i7);
                        if (iM262d != -1) {
                            abstractC0179erM1327A2 = bv4.m1327A(viewTreeObserverOnGlobalLayoutListenerC0429lj2.getAndroidViewsHandler$ui(), iM262d);
                            if (abstractC0179erM1327A2 != null) {
                                r1.setTraversalBefore(abstractC0179erM1327A2);
                                viewTreeObserverOnGlobalLayoutListenerC0429lj = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
                            } else {
                                viewTreeObserverOnGlobalLayoutListenerC0429lj = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
                                r1.setTraversalBefore(viewTreeObserverOnGlobalLayoutListenerC0429lj, iM262d);
                            }
                            ?? r6 = c0931z3;
                            r13.m9851e(i7, c0931z5, r13.f32397L, r6);
                            r4 = r6;
                        } else {
                            r4 = c0931z3;
                            viewTreeObserverOnGlobalLayoutListenerC0429lj = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
                        }
                        iM262d2 = r13.f32396K.m262d(i7);
                        if (iM262d2 != -1 && (abstractC0179erM1327A = bv4.m1327A(viewTreeObserverOnGlobalLayoutListenerC0429lj.getAndroidViewsHandler$ui(), iM262d2)) != null) {
                            r1.setTraversalAfter(abstractC0179erM1327A);
                            r13.m9851e(i7, c0931z5, r13.f32398M, r4);
                        }
                        str2 = (String) jt4.m5863k(c38Var4, C0823w5.f38218m);
                        if (str2 != null) {
                            c0931z5.m12862g(str2);
                        }
                        c0931z6 = c0931z5;
                        r14 = r13;
                    } else {
                        viewOnAttachStateChangeListenerC0689sj = viewOnAttachStateChangeListenerC0689sj2;
                    }
                    r13 = viewOnAttachStateChangeListenerC0689sj;
                    r1.setVisibleToUser(!C0860x5.m11834C(h38Var4));
                    if (h38Var4.m4375n()) {
                        h38VarM4373l2 = h38Var4.m4373l();
                        h38VarM4373l2.getClass();
                    } else {
                        h38VarM4373l2 = h38Var4;
                    }
                    if (h38VarM4373l2.m4374m().m10736j()) {
                        r1.setVisibleToUser(false);
                    }
                    objM12116g10 = xe5Var.m12116g(l38.f19081k);
                    if (objM12116g10 == null) {
                        objM12116g10 = c0931z3;
                    }
                    mr4Var = (mr4) objM12116g10;
                    if (mr4Var != null) {
                        z4 = mr4Var.f22667a;
                        if (z4) {
                            i23 = 1;
                        } else {
                            i23 = 1;
                        }
                        r2.setLiveRegion(i23);
                    }
                    r1.setClickable(false);
                    c0191f2 = (C0191f2) jt4.m5863k(c38Var3, b38.f2016b);
                    if (c0191f2 != null) {
                        boolean zM12812k5 = z14.m12812k(jt4.m5863k(c38Var3, l38.f19062K), bool2);
                        if (tr7Var3 == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        r1.setClickable(z3);
                        if (kg3.m6297t(h38Var4)) {
                            c0931z5.m12857a(new C0746u2(16, c0191f2.f8731a));
                        }
                    }
                    r1.setLongClickable(false);
                    c0191f3 = (C0191f2) jt4.m5863k(c38Var3, b38.f2017c);
                    if (c0191f3 != null) {
                        r1.setLongClickable(true);
                        if (kg3.m6297t(h38Var4)) {
                            c0931z5.m12857a(new C0746u2(32, c0191f3.f8731a));
                        }
                    }
                    c0191f4 = (C0191f2) jt4.m5863k(c38Var3, b38.f2031q);
                    if (c0191f4 != null) {
                        c0931z5.m12857a(new C0746u2(16384, c0191f4.f8731a));
                    }
                    if (kg3.m6297t(h38Var4)) {
                        c0191f10 = (C0191f2) jt4.m5863k(c38Var3, b38.f2025k);
                        if (c0191f10 != null) {
                            c0931z5.m12857a(new C0746u2(2097152, c0191f10.f8731a));
                        }
                        c0191f11 = (C0191f2) jt4.m5863k(c38Var3, b38.f2030p);
                        if (c0191f11 != null) {
                            c0931z5.m12857a(new C0746u2(android.R.id.accessibilityActionImeEnter, c0191f11.f8731a));
                        }
                        c0191f12 = (C0191f2) jt4.m5863k(c38Var3, b38.f2032r);
                        if (c0191f12 != null) {
                            c0931z5.m12857a(new C0746u2(65536, c0191f12.f8731a));
                        }
                        c0191f13 = (C0191f2) jt4.m5863k(c38Var3, b38.f2033s);
                        if (c0191f13 != null) {
                            primaryClipDescription = ((d65) viewTreeObserverOnGlobalLayoutListenerC0429lj2.getClipboardManager()).m2256k().getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                c0931z5.m12857a(new C0746u2(32768, c0191f13.f8731a));
                            }
                        }
                    }
                    strM9838o = ViewOnAttachStateChangeListenerC0689sj.m9838o(h38Var4);
                    if (strM9838o != null) {
                        r2.setTextSelection(r13.m9859m(h38Var4), r13.m9858l(h38Var4));
                        c0191f9 = (C0191f2) jt4.m5863k(c38Var3, b38.f2024j);
                        if (c0191f9 != null) {
                            r5 = c0191f9.f8731a;
                        } else {
                            r5 = c0931z3;
                        }
                        c0931z5.m12857a(new C0746u2(131072, r5));
                        r1.addAction(256);
                        r1.addAction(512);
                        r1.setMovementGranularities(11);
                        list3 = (List) jt4.m5863k(c38Var3, l38.f19071a);
                        if (list3 != null) {
                            M10252u = te4Var2.m10252u();
                            while (true) {
                                if (M10252u == 0) {
                                    M10252u = c0931z3;
                                    break;
                                }
                                c38VarM10254w2 = M10252u.m10254w();
                                if (c38VarM10254w2 == null) {
                                }
                                M10252u = M10252u.m10252u();
                            }
                            if (M10252u == 0) {
                                r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                            } else {
                                c38VarM10254w = M10252u.m10254w();
                                if (c38VarM10254w != null) {
                                    objM12116g19 = c38VarM10254w.f3627i.m12116g(l38.f19082l);
                                    if (objM12116g19 == null) {
                                        objM12116g19 = c0931z3;
                                    }
                                    zM12812k = z14.m12812k(objM12116g19, Boolean.TRUE);
                                } else {
                                    zM12812k = false;
                                }
                                if (zM12812k) {
                                    r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                                }
                            }
                        } else {
                            M10252u = te4Var2.m10252u();
                            while (true) {
                                if (M10252u == 0) {
                                    M10252u = c0931z3;
                                    break;
                                }
                                c38VarM10254w2 = M10252u.m10254w();
                                if (c38VarM10254w2 == null) {
                                }
                                M10252u = M10252u.m10252u();
                            }
                            if (M10252u == 0) {
                                r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                            } else {
                                c38VarM10254w = M10252u.m10254w();
                                if (c38VarM10254w != null) {
                                    objM12116g19 = c38VarM10254w.f3627i.m12116g(l38.f19082l);
                                    if (objM12116g19 == null) {
                                        objM12116g19 = c0931z3;
                                    }
                                    zM12812k = z14.m12812k(objM12116g19, Boolean.TRUE);
                                } else {
                                    zM12812k = false;
                                }
                                if (zM12812k) {
                                    r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceM12860e = c0931z5.m12860e();
                    if (charSequenceM12860e != null) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (xe5Var.m12112c(l38.f19052A)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (xe5Var.m12112c(l38.f19070S)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    r2.setAvailableExtraData(arrayList);
                    da7Var = (da7) jt4.m5863k(c38Var3, l38.f19073c);
                    if (da7Var != null) {
                        f = da7Var.f5781a;
                        fb1Var = da7Var.f5782b;
                        n38Var4 = b38.f2023i;
                        if (xe5Var.m12112c(n38Var4)) {
                            c0931z5.m12862g("android.widget.SeekBar");
                        } else {
                            c0931z5.m12862g("android.widget.ProgressBar");
                        }
                        if (da7Var != da7.f5780d) {
                            r2.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, fb1Var.f9141a, fb1Var.f9142b, f));
                        }
                        if (xe5Var.m12112c(n38Var4)) {
                            f2 = fb1Var.f9142b;
                            f3 = fb1Var.f9141a;
                            if (f2 < f3) {
                                f2 = f3;
                            }
                            if (f < f2) {
                                c0931z5.m12857a(C0746u2.f34982e);
                            }
                            f4 = fb1Var.f9142b;
                            if (f3 > f4) {
                                f3 = f4;
                            }
                            if (f > f3) {
                                c0931z5.m12857a(C0746u2.f34983f);
                            }
                        }
                    }
                    if (kg3.m6297t(h38Var4)) {
                        c0931z5.m12857a(new C0746u2(android.R.id.accessibilityActionSetProgress, c0191f8.f8731a));
                    }
                    e65.m2779L(c0931z5, h38Var4);
                    objM12116g11 = h38Var4.m4372k().f3627i.m12116g(l38.f19077g);
                    if (objM12116g11 == null) {
                        objM12116g11 = c0931z3;
                    }
                    if (objM12116g11 == null) {
                        h38VarM4373l3 = h38Var4.m4373l();
                        if (h38VarM4373l3 != null) {
                            objM12116g16 = h38VarM4373l3.m4372k().f3627i.m12116g(l38.f19075e);
                            if (objM12116g16 == null) {
                                objM12116g16 = c0931z3;
                            }
                            if (objM12116g16 != null) {
                                objM12116g17 = h38VarM4373l3.m4372k().f3627i.m12116g(l38.f19076f);
                                if (objM12116g17 == null) {
                                    objM12116g17 = c0931z3;
                                }
                                ub1Var = (ub1) objM12116g17;
                                if (ub1Var != null) {
                                    if (h38Var4.m4372k().f3627i.m12112c(l38.f19062K)) {
                                        arrayList3 = new ArrayList();
                                        listM4371i2 = h38VarM4373l3.m4371i((4 & 1) != 0 ? !h38VarM4373l3.f12122b : false, (4 & 2) == 0);
                                        size6 = listM4371i2.size();
                                        i20 = 0;
                                        while (i19 < size6) {
                                            h38Var = (h38) listM4371i2.get(i19);
                                            if (h38Var.m4372k().f3627i.m12112c(l38.f19062K)) {
                                                arrayList3.add(h38Var);
                                                if (h38Var.f12123c.m10253v() < h38Var4.f12123c.m10253v()) {
                                                    i20++;
                                                }
                                            }
                                        }
                                        if (!arrayList3.isEmpty()) {
                                            zM2789m = e65.m2789m(arrayList3);
                                            if (zM2789m) {
                                                i21 = 0;
                                            } else {
                                                i21 = i20;
                                            }
                                            if (zM2789m) {
                                                i22 = i20;
                                            } else {
                                                i22 = 0;
                                            }
                                            objM12116g18 = h38Var4.m4372k().f3627i.m12116g(l38.f19062K);
                                            if (objM12116g18 == null) {
                                                objM12116g18 = Boolean.FALSE;
                                            }
                                            r1.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i21, 1, i22, 1, false, ((Boolean) objM12116g18).booleanValue()));
                                        }
                                    }
                                } else if (h38Var4.m4372k().f3627i.m12112c(l38.f19062K)) {
                                    arrayList3 = new ArrayList();
                                    listM4371i2 = h38VarM4373l3.m4371i((4 & 1) != 0 ? !h38VarM4373l3.f12122b : false, (4 & 2) == 0);
                                    size6 = listM4371i2.size();
                                    i20 = 0;
                                    while (i19 < size6) {
                                        h38Var = (h38) listM4371i2.get(i19);
                                        if (h38Var.m4372k().f3627i.m12112c(l38.f19062K)) {
                                            arrayList3.add(h38Var);
                                            if (h38Var.f12123c.m10253v() < h38Var4.f12123c.m10253v()) {
                                                i20++;
                                            }
                                        }
                                    }
                                    if (!arrayList3.isEmpty()) {
                                        zM2789m = e65.m2789m(arrayList3);
                                        if (zM2789m) {
                                            i21 = 0;
                                        } else {
                                            i21 = i20;
                                        }
                                        if (zM2789m) {
                                            i22 = i20;
                                        } else {
                                            i22 = 0;
                                        }
                                        objM12116g18 = h38Var4.m4372k().f3627i.m12116g(l38.f19062K);
                                        if (objM12116g18 == null) {
                                            objM12116g18 = Boolean.FALSE;
                                        }
                                        r1.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i21, 1, i22, 1, false, ((Boolean) objM12116g18).booleanValue()));
                                    }
                                }
                            }
                        }
                    } else {
                        px7.m8567c();
                    }
                    ux7Var = (ux7) jt4.m5863k(c38Var3, l38.f19092v);
                    C0191f2 c0191f15 = (C0191f2) jt4.m5863k(c38Var3, b38.f2018d);
                    if (ux7Var != null) {
                        objM12116g14 = h38Var4.m4372k().f3627i.m12116g(l38.f19076f);
                        if (objM12116g14 == null) {
                            objM12116g14 = c0931z3;
                        }
                        if (objM12116g14 == null) {
                            objM12116g15 = h38Var4.m4372k().f3627i.m12116g(l38.f19075e);
                            if (objM12116g15 == null) {
                                objM12116g15 = c0931z3;
                            }
                            if (objM12116g15 == null) {
                                c0931z5.m12862g("android.widget.HorizontalScrollView");
                            }
                        }
                        if (((Number) ux7Var.f36262b.mo240b()).floatValue() > 0.0f) {
                            r1.setScrollable(true);
                        }
                        if (kg3.m6297t(h38Var4)) {
                            zM9841u = ViewOnAttachStateChangeListenerC0689sj.m9841u(ux7Var);
                            ce4Var = ce4.f4131j;
                            if (zM9841u) {
                                c0931z5.m12857a(C0746u2.f34982e);
                                te4Var = te4Var2;
                                if (te4Var.f33822H == ce4Var) {
                                    c0746u3 = C0746u2.f34985h;
                                } else {
                                    c0746u3 = C0746u2.f34987j;
                                }
                                c0931z5.m12857a(c0746u3);
                            } else {
                                te4Var = te4Var2;
                            }
                            if (ViewOnAttachStateChangeListenerC0689sj.m9840t(ux7Var)) {
                                c0931z5.m12857a(C0746u2.f34983f);
                                if (te4Var.f33822H == ce4Var) {
                                    c0746u2 = C0746u2.f34987j;
                                } else {
                                    c0746u2 = C0746u2.f34985h;
                                }
                                c0931z5.m12857a(c0746u2);
                            }
                        }
                    }
                    ux7Var2 = (ux7) jt4.m5863k(c38Var3, l38.f19093w);
                    if (ux7Var2 != null) {
                        objM12116g12 = h38Var4.m4372k().f3627i.m12116g(l38.f19076f);
                        if (objM12116g12 == null) {
                            objM12116g12 = c0931z3;
                        }
                        if (objM12116g12 == null) {
                            objM12116g13 = h38Var4.m4372k().f3627i.m12116g(l38.f19075e);
                            if (objM12116g13 == null) {
                                objM12116g13 = c0931z3;
                            }
                            if (objM12116g13 == null) {
                                c0931z5.m12862g("android.widget.ScrollView");
                            }
                        }
                        if (((Number) ux7Var2.f36262b.mo240b()).floatValue() > 0.0f) {
                            r1.setScrollable(true);
                        }
                        if (kg3.m6297t(h38Var4)) {
                            if (ViewOnAttachStateChangeListenerC0689sj.m9841u(ux7Var2)) {
                                c0931z5.m12857a(C0746u2.f34982e);
                                c0931z5.m12857a(C0746u2.f34986i);
                            }
                            if (ViewOnAttachStateChangeListenerC0689sj.m9840t(ux7Var2)) {
                                c0931z5.m12857a(C0746u2.f34983f);
                                c0931z5.m12857a(C0746u2.f34984g);
                            }
                        }
                    }
                    i8 = Build.VERSION.SDK_INT;
                    if (i8 >= 29) {
                        kf2.m6227g(c0931z5, h38Var4);
                    }
                    charSequence = (CharSequence) jt4.m5863k(c38Var3, l38.f19074d);
                    if (i8 >= 28) {
                        r1.setPaneTitle(charSequence);
                    } else {
                        r1.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                    }
                    if (kg3.m6297t(h38Var4)) {
                        c38Var4 = c38Var3;
                    } else {
                        c0191f5 = (C0191f2) jt4.m5863k(c38Var3, b38.f2034t);
                        if (c0191f5 != null) {
                            c0931z5.m12857a(new C0746u2(262144, c0191f5.f8731a));
                        }
                        c0191f6 = (C0191f2) jt4.m5863k(c38Var3, b38.f2035u);
                        if (c0191f6 != null) {
                            c0931z5.m12857a(new C0746u2(524288, c0191f6.f8731a));
                        }
                        c0191f7 = (C0191f2) jt4.m5863k(c38Var3, b38.f2036v);
                        if (c0191f7 != null) {
                            c0931z5.m12857a(new C0746u2(1048576, c0191f7.f8731a));
                        }
                        n38Var3 = b38.f2038x;
                        if (xe5Var.m12112c(n38Var3)) {
                            list2 = (List) c38Var3.m1517f(n38Var3);
                            size2 = list2.size();
                            be5Var2 = be5Var;
                            i9 = be5Var2.f2555b;
                            if (size2 < i9) {
                                fr2.m3619r(tc5.m10168k(i9, "Can't have more than ", " custom actions for one widget"));
                                return c0931z3;
                            }
                            i10 = 0;
                            jf8Var3 = new jf8(0);
                            le5VarM535a = ap5.m535a();
                            jf8Var4 = jf8Var2;
                            if (jf8Var4.f16167i) {
                                j15.m5456l(jf8Var4);
                            }
                            if (j15.m5451g(jf8Var4.f16170l, i7, jf8Var4.f16168j) >= 0) {
                                le5Var = (le5) j15.m5455k(jf8Var4, i7);
                                be5Var3 = new be5();
                                iArr = be5Var2.f2554a;
                                while (i10 < i12) {
                                    be5Var3.m1122a(iArr[i10]);
                                    i10++;
                                }
                                arrayList2 = new ArrayList();
                                size4 = list2.size();
                                i13 = 0;
                                while (i13 < size4) {
                                    int i49 = size4;
                                    iu1Var = (iu1) list2.get(i13);
                                    le5Var.getClass();
                                    int i410 = i13;
                                    str3 = iu1Var.f15216a;
                                    if (le5Var.m6779d(str3) >= 0) {
                                        iM6780e = le5Var.m6780e(str3);
                                        jf8Var3.m5693d(iM6780e, str3);
                                        le5VarM535a.m6783h(iM6780e, str3);
                                        iArr2 = be5Var3.f2554a;
                                        i15 = be5Var3.f2555b;
                                        i16 = 0;
                                        while (true) {
                                            if (i16 < i15) {
                                                i17 = -1;
                                                break;
                                            }
                                            i18 = i16;
                                            if (iM6780e == iArr2[i18]) {
                                                i17 = i18;
                                                break;
                                            }
                                            i16 = i18 + 1;
                                        }
                                        if (i17 >= 0) {
                                            be5Var3.m1126e(i17);
                                        }
                                        c0931z5.m12857a(new C0746u2(iM6780e, str3));
                                    } else {
                                        arrayList2.add(iu1Var);
                                    }
                                    i13 = i410 + 1;
                                    size4 = i49;
                                    le5Var = le5Var;
                                    c38Var3 = c38Var3;
                                }
                                c38Var4 = c38Var3;
                                size5 = arrayList2.size();
                                while (i14 < size5) {
                                    iu1 iu1Var4 = (iu1) arrayList2.get(i14);
                                    int iM1124c3 = be5Var3.m1124c(i14);
                                    String str7 = iu1Var4.f15216a;
                                    jf8Var3.m5693d(iM1124c3, str7);
                                    le5VarM535a.m6783h(iM1124c3, str7);
                                    c0931z5.m12857a(new C0746u2(iM1124c3, str7));
                                }
                            } else {
                                c38Var4 = c38Var3;
                                size3 = list2.size();
                                while (i11 < size3) {
                                    iu1 iu1Var5 = (iu1) list2.get(i11);
                                    int iM1124c4 = be5Var2.m1124c(i11);
                                    String str8 = iu1Var5.f15216a;
                                    jf8Var3.m5693d(iM1124c4, str8);
                                    le5VarM535a.m6783h(iM1124c4, str8);
                                    c0931z5.m12857a(new C0746u2(iM1124c4, str8));
                                }
                            }
                            r13.f32421z.m5693d(i7, jf8Var3);
                            jf8Var4.m5693d(i7, le5VarM535a);
                        } else {
                            c38Var4 = c38Var3;
                        }
                    }
                    zM6269D = kg3.m6269D(h38Var4, resources);
                    if (Build.VERSION.SDK_INT >= 28) {
                        r1.setScreenReaderFocusable(zM6269D);
                    } else {
                        c0931z5.m12861f(1, zM6269D);
                    }
                    iM262d = r13.f32395J.m262d(i7);
                    if (iM262d != -1) {
                        abstractC0179erM1327A2 = bv4.m1327A(viewTreeObserverOnGlobalLayoutListenerC0429lj2.getAndroidViewsHandler$ui(), iM262d);
                        if (abstractC0179erM1327A2 != null) {
                            r1.setTraversalBefore(abstractC0179erM1327A2);
                            viewTreeObserverOnGlobalLayoutListenerC0429lj = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
                        } else {
                            viewTreeObserverOnGlobalLayoutListenerC0429lj = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
                            r1.setTraversalBefore(viewTreeObserverOnGlobalLayoutListenerC0429lj, iM262d);
                        }
                        ?? r7 = c0931z3;
                        r13.m9851e(i7, c0931z5, r13.f32397L, r7);
                        r4 = r7;
                    } else {
                        r4 = c0931z3;
                        viewTreeObserverOnGlobalLayoutListenerC0429lj = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
                    }
                    iM262d2 = r13.f32396K.m262d(i7);
                    if (iM262d2 != -1) {
                        r1.setTraversalAfter(abstractC0179erM1327A);
                        r13.m9851e(i7, c0931z5, r13.f32398M, r4);
                    }
                    str2 = (String) jt4.m5863k(c38Var4, C0823w5.f38218m);
                    if (str2 != null) {
                        c0931z5.m12862g(str2);
                    }
                    c0931z6 = c0931z5;
                    r14 = r13;
                } else if (Build.VERSION.SDK_INT >= 34 ? AbstractC0337j2.m5484k(accessibilityManager) : true) {
                    accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                    c0931z2 = new C0931z2(accessibilityNodeInfoObtain);
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 34) {
                        AbstractC0337j2.m5486m(accessibilityNodeInfoObtain, zM12812k3);
                    } else {
                        c0931z2.m12861f(64, zM12812k3);
                    }
                    if (i == -1) {
                        parentForAccessibility = viewTreeObserverOnGlobalLayoutListenerC0429lj2.getParentForAccessibility();
                        c0931z3 = null;
                        if (parentForAccessibility instanceof View) {
                            view = (View) parentForAccessibility;
                        } else {
                            view = null;
                        }
                        c0931z2.f42727b = -1;
                        accessibilityNodeInfoObtain.setParent(view);
                    } else {
                        c0931z3 = null;
                        h38VarM4373l = h38Var4.m4373l();
                        if (h38VarM4373l != null) {
                            numValueOf = Integer.valueOf(h38VarM4373l.f12126f);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            sy3.m9966c("semanticsNode " + i + " has null parent");
                            fr2.m3617p();
                            return null;
                        }
                        iIntValue = numValueOf.intValue();
                        if (iIntValue == viewTreeObserverOnGlobalLayoutListenerC0429lj2.getSemanticsOwner().m6008a().f12126f) {
                            iIntValue = -1;
                        }
                        c0931z2.f42727b = iIntValue;
                        accessibilityNodeInfoObtain.setParent(viewTreeObserverOnGlobalLayoutListenerC0429lj2, iIntValue);
                    }
                    c0931z2.f42728c = i;
                    accessibilityNodeInfoObtain.setSource(viewTreeObserverOnGlobalLayoutListenerC0429lj2, i);
                    accessibilityNodeInfoObtain.setBoundsInScreen(viewOnAttachStateChangeListenerC0689sj2.m9852f(j38Var2));
                    ae5Var = viewOnAttachStateChangeListenerC0689sj2.f32403R;
                    jf8Var = viewOnAttachStateChangeListenerC0689sj2.f32386A;
                    resources = viewTreeObserverOnGlobalLayoutListenerC0429lj2.getContext().getResources();
                    c0931z2.m12862g("android.view.View");
                    c38Var = h38Var4.f12124d;
                    xe5Var = c38Var.f3627i;
                    if (xe5Var.m12112c(l38.f19058G)) {
                        c0931z2.m12862g("android.widget.EditText");
                    }
                    if (xe5Var.m12112c(l38.f19054C)) {
                        c0931z2.m12862g("android.widget.TextView");
                    }
                    objM12116g = xe5Var.m12116g(l38.f19096z);
                    if (objM12116g == null) {
                        objM12116g = c0931z3;
                    }
                    tr7Var = (tr7) objM12116g;
                    if (tr7Var != null) {
                        b2 = tr7Var.f34579a;
                        if (h38Var4.m4375n()) {
                            jf8Var2 = jf8Var;
                            b3 = 4;
                            be5Var = be5Var4;
                        } else {
                            jf8Var2 = jf8Var;
                            b3 = 4;
                            be5Var = be5Var4;
                            if (h38Var4.m4371i((4 & 1) != 0 ? !h38Var4.f12122b : false, (4 & 2) == 0).isEmpty()) {
                            }
                        }
                        if (b2 == b3) {
                            accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                        } else if (b2 == 2) {
                            accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                        } else {
                            strM1331E = bv4.m1331E(b2);
                            if (b2 == 5) {
                                c0931z2.m12862g(strM1331E);
                            } else {
                                c0931z2.m12862g(strM1331E);
                            }
                        }
                    } else {
                        be5Var = be5Var4;
                        jf8Var2 = jf8Var;
                    }
                    accessibilityNodeInfoObtain.setPackageName(viewTreeObserverOnGlobalLayoutListenerC0429lj2.getContext().getPackageName());
                    accessibilityNodeInfoObtain.setImportantForAccessibility(C0860x5.m11835D(h38Var4));
                    if (i2 >= 34) {
                        zM5484k = AbstractC0337j2.m5484k(accessibilityManager);
                    } else {
                        zM5484k = true;
                    }
                    listM4371i = h38Var4.m4371i((4 & 1) != 0 ? !h38Var4.f12122b : false, (4 & 2) == 0);
                    size = listM4371i.size();
                    z = zM5484k;
                    i3 = 0;
                    i4 = 0;
                    while (i4 < size) {
                        List list6 = listM4371i;
                        h38Var2 = (h38) listM4371i.get(i4);
                        int i411 = size;
                        n04VarM9860n = viewOnAttachStateChangeListenerC0689sj2.m9860n();
                        int i412 = i4;
                        i39 = h38Var2.f12126f;
                        if (n04VarM9860n.m7395a(i39)) {
                            abstractC0179er = viewTreeObserverOnGlobalLayoutListenerC0429lj2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(h38Var2.f12123c);
                            if (i39 == -1) {
                                if (abstractC0179er != null) {
                                    accessibilityNodeInfoObtain.addChild(abstractC0179er);
                                } else {
                                    j38Var = (j38) viewOnAttachStateChangeListenerC0689sj2.m9860n().m7396b(i39);
                                    if (j38Var != null) {
                                        zM12812k2 = false;
                                    } else {
                                        zM12812k2 = false;
                                    }
                                    if (z) {
                                        accessibilityNodeInfoObtain.addChild(viewTreeObserverOnGlobalLayoutListenerC0429lj2, i39);
                                    } else {
                                        accessibilityNodeInfoObtain.addChild(viewTreeObserverOnGlobalLayoutListenerC0429lj2, i39);
                                    }
                                }
                                ae5Var.m264f(i39, i3);
                                i3++;
                            }
                        }
                        i4 = i412 + 1;
                        size = i411;
                        listM4371i = list6;
                    }
                    i5 = viewOnAttachStateChangeListenerC0689sj2.f32414s;
                    accessibilityNodeInfo = c0931z2.f42726a;
                    if (i == i5) {
                        accessibilityNodeInfo.setAccessibilityFocused(true);
                        c0931z2.m12857a(C0746u2.f34981d);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        c0931z2.m12857a(C0746u2.f34980c);
                    }
                    c0699stM6266A = kg3.m6266A(h38Var4);
                    if (c0699stM6266A != null) {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj2.getFontFamilyResolver();
                        density = viewTreeObserverOnGlobalLayoutListenerC0429lj2.getDensity();
                        j05Var = viewOnAttachStateChangeListenerC0689sj2.f32399N;
                        String str9 = c0699stM6266A.f32825j;
                        list4 = c0699stM6266A.f32824i;
                        spannableString = new SpannableString(str9);
                        arrayList4 = c0699stM6266A.f32826k;
                        if (arrayList4 != null) {
                            size12 = arrayList4.size();
                            i33 = 0;
                            while (i33 < size12) {
                                int i413 = size12;
                                C0662rt c0662rt8 = (C0662rt) arrayList4.get(i33);
                                ArrayList arrayList8 = arrayList4;
                                ff8 ff8Var2 = (ff8) c0662rt8.f31100a;
                                int i414 = i33;
                                i34 = c0662rt8.f31101b;
                                i35 = c0662rt8.f31102c;
                                tr7 tr7Var5 = tr7Var;
                                c38 c38Var7 = c38Var;
                                jMo2154b = ff8Var2.f9316a.mo2154b();
                                AccessibilityNodeInfo accessibilityNodeInfo7 = accessibilityNodeInfoObtain;
                                C0931z2 c0931z8 = c0931z2;
                                long j3 = ff8Var2.f9317b;
                                p13Var = ff8Var2.f9318c;
                                j13Var = ff8Var2.f9319d;
                                ew8Var = ff8Var2.f9325j;
                                bt4 bt4Var2 = ff8Var2.f9326k;
                                C0699st c0699st3 = c0699stM6266A;
                                AccessibilityNodeInfo accessibilityNodeInfo8 = accessibilityNodeInfo;
                                j = ff8Var2.f9327l;
                                ms8Var = ff8Var2.f9328m;
                                dw8Var = ff8Var2.f9316a;
                                jMo2154b2 = dw8Var.mo2154b();
                                int i415 = bc1.f2456j;
                                if (ua9.m10669a(jMo2154b, jMo2154b2)) {
                                    uc1Var = dw8Var;
                                } else if (jMo2154b != 16) {
                                    uc1Var = new uc1(jMo2154b);
                                } else {
                                    uc1Var = cw8.f5219a;
                                }
                                cp4.m2012S(spannableString, uc1Var.mo2154b(), i34, i35);
                                spannableString3 = spannableString;
                                cp4.m2013T(spannableString3, j3, density, i34, i35);
                                if (p13Var == null) {
                                    if (j13Var != null) {
                                        p13Var2 = p13.f26601m;
                                    } else {
                                        i36 = 33;
                                    }
                                    if (ms8Var != null) {
                                        i37 = ms8Var.f22730a;
                                        if ((i37 | 1) == i37) {
                                            spannableString3.setSpan(new UnderlineSpan(), i34, i35, i36);
                                        }
                                        if ((i37 | 2) == i37) {
                                            spannableString3.setSpan(new StrikethroughSpan(), i34, i35, i36);
                                        }
                                    }
                                    if (ew8Var != null) {
                                        spannableString3.setSpan(new ScaleXSpan(ew8Var.f8506a), i34, i35, i36);
                                    }
                                    cp4.m2014U(spannableString3, bt4Var2, i34, i35);
                                    if (j != 16) {
                                        spannableString3.setSpan(new BackgroundColorSpan(jo7.m5793P(j)), i34, i35, i36);
                                    }
                                    i33 = i414 + 1;
                                    spannableString = spannableString3;
                                    size12 = i413;
                                    arrayList4 = arrayList8;
                                    c38Var = c38Var7;
                                    tr7Var = tr7Var5;
                                    c0931z2 = c0931z8;
                                    accessibilityNodeInfoObtain = accessibilityNodeInfo7;
                                    accessibilityNodeInfo = accessibilityNodeInfo8;
                                    c0699stM6266A = c0699st3;
                                } else {
                                    p13Var2 = p13Var;
                                }
                                if (j13Var != null) {
                                    i38 = j13Var.f15492a;
                                } else {
                                    i38 = 0;
                                }
                                StyleSpan styleSpan2 = new StyleSpan(C0863x8.m11931F(p13Var2, i38));
                                i36 = 33;
                                spannableString3.setSpan(styleSpan2, i34, i35, 33);
                                if (ms8Var != null) {
                                    i37 = ms8Var.f22730a;
                                    if ((i37 | 1) == i37) {
                                        spannableString3.setSpan(new UnderlineSpan(), i34, i35, i36);
                                    }
                                    if ((i37 | 2) == i37) {
                                        spannableString3.setSpan(new StrikethroughSpan(), i34, i35, i36);
                                    }
                                }
                                if (ew8Var != null) {
                                    spannableString3.setSpan(new ScaleXSpan(ew8Var.f8506a), i34, i35, i36);
                                }
                                cp4.m2014U(spannableString3, bt4Var2, i34, i35);
                                if (j != 16) {
                                    spannableString3.setSpan(new BackgroundColorSpan(jo7.m5793P(j)), i34, i35, i36);
                                }
                                i33 = i414 + 1;
                                spannableString = spannableString3;
                                size12 = i413;
                                arrayList4 = arrayList8;
                                c38Var = c38Var7;
                                tr7Var = tr7Var5;
                                c0931z2 = c0931z8;
                                accessibilityNodeInfoObtain = accessibilityNodeInfo7;
                                accessibilityNodeInfo = accessibilityNodeInfo8;
                                c0699stM6266A = c0699st3;
                            }
                        }
                        C0699st c0699st4 = c0699stM6266A;
                        AccessibilityNodeInfo accessibilityNodeInfo9 = accessibilityNodeInfo;
                        tr7Var2 = tr7Var;
                        c38Var2 = c38Var;
                        accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                        c0931z4 = c0931z2;
                        spannableString2 = spannableString;
                        int length3 = str9.length();
                        arrayList5 = wn2.f38991i;
                        if (list4 != null) {
                            arrayList6 = new ArrayList(list4.size());
                            size11 = list4.size();
                            for (i32 = 0; i32 < size11; i32++) {
                                Object obj4 = list4.get(i32);
                                c0662rt4 = (C0662rt) obj4;
                                if (!(c0662rt4.f31100a instanceof bj9)) {
                                }
                            }
                        } else {
                            arrayList6 = arrayList5;
                        }
                        size7 = arrayList6.size();
                        for (i24 = 0; i24 < size7; i24++) {
                            C0662rt c0662rt9 = (C0662rt) arrayList6.get(i24);
                            bj9Var = (bj9) c0662rt9.f31100a;
                            i30 = c0662rt9.f31101b;
                            i31 = c0662rt9.f31102c;
                            if (bj9Var instanceof bj9) {
                                fr2.m3615n();
                                return c0931z3;
                            }
                            spannableString2.setSpan(new TtsSpan.VerbatimBuilder(bj9Var.f2769a).build(), i30, i31, 33);
                        }
                        int length4 = str9.length();
                        if (list4 != null) {
                            arrayList5 = new ArrayList(list4.size());
                            size10 = list4.size();
                            for (i29 = 0; i29 < size10; i29++) {
                                Object obj5 = list4.get(i29);
                                c0662rt3 = (C0662rt) obj5;
                                if (!(c0662rt3.f31100a instanceof wd9)) {
                                }
                            }
                        }
                        size8 = arrayList5.size();
                        for (i25 = 0; i25 < size8; i25++) {
                            C0662rt c0662rt10 = (C0662rt) arrayList5.get(i25);
                            wd9Var = (wd9) c0662rt10.f31100a;
                            int i416 = c0662rt10.f31101b;
                            int i417 = c0662rt10.f31102c;
                            weakHashMap3 = (WeakHashMap) j05Var.f15462j;
                            uRLSpan2 = weakHashMap3.get(wd9Var);
                            if (uRLSpan2 == null) {
                                uRLSpan2 = new URLSpan(wd9Var.f38601a);
                                weakHashMap3.put(wd9Var, uRLSpan2);
                            }
                            spannableString2.setSpan((URLSpan) uRLSpan2, i416, i417, 33);
                        }
                        listM9920a = c0699st4.m9920a(str9.length());
                        size9 = listM9920a.size();
                        for (i26 = 0; i26 < size9; i26++) {
                            c0662rt = (C0662rt) listM9920a.get(i26);
                            i27 = c0662rt.f31101b;
                            obj = c0662rt.f31100a;
                            i28 = c0662rt.f31102c;
                            if (i27 != i28) {
                                uo4Var = (uo4) obj;
                                if (uo4Var instanceof to4) {
                                    obj.getClass();
                                    to4Var = (to4) obj;
                                    c0662rt2 = new C0662rt(i27, i28, to4Var);
                                    weakHashMap2 = (WeakHashMap) j05Var.f15463k;
                                    uRLSpan = weakHashMap2.get(c0662rt2);
                                    if (uRLSpan == null) {
                                        uRLSpan = new URLSpan(to4Var.f34441a);
                                        weakHashMap2.put(c0662rt2, uRLSpan);
                                    }
                                    spannableString2.setSpan((URLSpan) uRLSpan, i27, i28, 33);
                                } else {
                                    weakHashMap = (WeakHashMap) j05Var.f15464l;
                                    th1Var = weakHashMap.get(c0662rt);
                                    if (th1Var == null) {
                                        th1Var = new th1(uo4Var);
                                        weakHashMap.put(c0662rt, th1Var);
                                    }
                                    spannableString2.setSpan((ClickableSpan) th1Var, i27, i28, 33);
                                }
                            }
                        }
                        r1 = accessibilityNodeInfo9;
                        r0 = (SpannableString) ViewOnAttachStateChangeListenerC0689sj.m9837K(spannableString2);
                    } else {
                        ae5Var = ae5Var;
                        tr7Var2 = tr7Var;
                        c38Var2 = c38Var;
                        accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                        c0931z4 = c0931z2;
                        r0 = c0931z3;
                        r1 = accessibilityNodeInfo;
                    }
                    r1.setText(r0);
                    n38Var = l38.f19066O;
                    if (xe5Var.m12112c(n38Var)) {
                        AccessibilityNodeInfo accessibilityNodeInfo10 = accessibilityNodeInfo2;
                        accessibilityNodeInfo10.setContentInvalid(true);
                        objM12116g20 = xe5Var.m12116g(n38Var);
                        if (objM12116g20 == null) {
                            objM12116g20 = c0931z3;
                        }
                        accessibilityNodeInfo10.setError((CharSequence) objM12116g20);
                        r2 = accessibilityNodeInfo10;
                    } else {
                        r2 = accessibilityNodeInfo2;
                    }
                    strM6303z = kg3.m6303z(h38Var4, resources);
                    if (Build.VERSION.SDK_INT >= 30) {
                        AbstractC0783v2.m10936j(r1, strM6303z);
                    } else {
                        r1.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strM6303z);
                    }
                    r2.setCheckable(kg3.m6302y(h38Var4));
                    objM12116g2 = xe5Var.m12116g(l38.f19063L);
                    if (objM12116g2 == null) {
                        objM12116g2 = c0931z3;
                    }
                    vz8Var = (vz8) objM12116g2;
                    if (vz8Var != null) {
                        if (vz8Var == vz8.f37858i) {
                            r1.setChecked(true);
                        } else if (vz8Var == vz8.f37859j) {
                            r1.setChecked(false);
                        }
                    }
                    objM12116g3 = xe5Var.m12116g(l38.f19062K);
                    if (objM12116g3 == null) {
                        objM12116g3 = c0931z3;
                    }
                    bool = (Boolean) objM12116g3;
                    if (bool != null) {
                        zBooleanValue2 = bool.booleanValue();
                        tr7Var3 = tr7Var2;
                        if (tr7Var2 == null) {
                            i6 = 4;
                        } else {
                            i6 = 4;
                            if (tr7Var3.f34579a == 4) {
                                r2.setSelected(zBooleanValue2);
                            }
                        }
                        r1.setChecked(zBooleanValue2);
                    } else {
                        tr7Var3 = tr7Var2;
                        i6 = 4;
                    }
                    c38Var3 = c38Var2;
                    if (c38Var3.f3629k) {
                        objM12116g4 = xe5Var.m12116g(l38.f19071a);
                        if (objM12116g4 == null) {
                            objM12116g4 = c0931z3;
                        }
                        list = (List) objM12116g4;
                        if (list != null) {
                            r3 = (String) xb1.m12060k0(list);
                        } else {
                            r3 = c0931z3;
                        }
                        r2.setContentDescription(r3);
                    } else {
                        objM12116g4 = xe5Var.m12116g(l38.f19071a);
                        if (objM12116g4 == null) {
                            objM12116g4 = c0931z3;
                        }
                        list = (List) objM12116g4;
                        if (list != null) {
                            r3 = (String) xb1.m12060k0(list);
                        } else {
                            r3 = c0931z3;
                        }
                        r2.setContentDescription(r3);
                    }
                    objM12116g5 = xe5Var.m12116g(l38.f19052A);
                    if (objM12116g5 == null) {
                        objM12116g5 = c0931z3;
                    }
                    str = (String) objM12116g5;
                    if (str != null) {
                        h38VarM4373l4 = h38Var4;
                        while (true) {
                            if (h38VarM4373l4 != null) {
                                zBooleanValue = false;
                                break;
                            }
                            c38Var5 = h38VarM4373l4.f12124d;
                            n38Var5 = C0823w5.f38217l;
                            if (c38Var5.f3627i.m12112c(n38Var5)) {
                                zBooleanValue = ((Boolean) c38Var5.m1517f(n38Var5)).booleanValue();
                                break;
                            }
                            h38VarM4373l4 = h38VarM4373l4.m4373l();
                        }
                        if (zBooleanValue) {
                            r2.setViewIdResourceName(str);
                        }
                    }
                    objM12116g6 = xe5Var.m12116g(l38.f19078h);
                    if (objM12116g6 == null) {
                        objM12116g6 = c0931z3;
                    }
                    if (((dc9) objM12116g6) == null) {
                        c0931z5 = c0931z4;
                    } else if (Build.VERSION.SDK_INT >= 28) {
                        r1.setHeading(true);
                        c0931z5 = c0931z4;
                    } else {
                        c0931z5 = c0931z4;
                        c0931z5.m12861f(2, true);
                    }
                    objM12116g7 = xe5Var.m12116g(l38.f19079i);
                    if (objM12116g7 == null) {
                        objM12116g7 = c0931z3;
                    }
                    if (((dc9) objM12116g7) != null) {
                        if (Build.VERSION.SDK_INT >= 29) {
                            r2.setTextEntryKey(true);
                        } else {
                            c0931z5.m12861f(8, true);
                        }
                    }
                    i7 = i;
                    if (i7 != -1) {
                        iM262d3 = ae5Var.m262d(h38Var4.f12126f);
                        if (iM262d3 != -1) {
                            r2.setDrawingOrder(iM262d3);
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    r2.setPassword(xe5Var.m12112c(l38.f19065N));
                    objM12116g8 = xe5Var.m12116g(l38.f19068Q);
                    if (objM12116g8 == null) {
                        objM12116g8 = c0931z3;
                    }
                    bool2 = Boolean.TRUE;
                    r2.setEditable(z14.m12812k(objM12116g8, bool2));
                    objM12116g9 = xe5Var.m12116g(l38.f19069R);
                    if (objM12116g9 == null) {
                        objM12116g9 = c0931z3;
                    }
                    num = (Integer) objM12116g9;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    r2.setMaxTextLength(iIntValue2);
                    r2.setEnabled(kg3.m6297t(h38Var4));
                    n38Var2 = l38.f19082l;
                    r2.setFocusable(xe5Var.m12112c(n38Var2));
                    if (r2.isFocusable()) {
                        r2.setFocused(((Boolean) c38Var3.m1517f(n38Var2)).booleanValue());
                        if (r2.isFocused()) {
                            r1.addAction(2);
                            ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj4 = viewOnAttachStateChangeListenerC0689sj2;
                            viewOnAttachStateChangeListenerC0689sj4.f32415t = i7;
                            viewOnAttachStateChangeListenerC0689sj = viewOnAttachStateChangeListenerC0689sj4;
                        } else {
                            r13 = viewOnAttachStateChangeListenerC0689sj2;
                            r1.addAction(1);
                        }
                        r1.setVisibleToUser(!C0860x5.m11834C(h38Var4));
                        if (h38Var4.m4375n()) {
                            h38VarM4373l2 = h38Var4.m4373l();
                            h38VarM4373l2.getClass();
                        } else {
                            h38VarM4373l2 = h38Var4;
                        }
                        if (h38VarM4373l2.m4374m().m10736j()) {
                            r1.setVisibleToUser(false);
                        }
                        objM12116g10 = xe5Var.m12116g(l38.f19081k);
                        if (objM12116g10 == null) {
                            objM12116g10 = c0931z3;
                        }
                        mr4Var = (mr4) objM12116g10;
                        if (mr4Var != null) {
                            z4 = mr4Var.f22667a;
                            if (z4) {
                                i23 = 1;
                            } else {
                                i23 = 1;
                            }
                            r2.setLiveRegion(i23);
                        }
                        r1.setClickable(false);
                        c0191f2 = (C0191f2) jt4.m5863k(c38Var3, b38.f2016b);
                        if (c0191f2 != null) {
                            boolean zM12812k6 = z14.m12812k(jt4.m5863k(c38Var3, l38.f19062K), bool2);
                            if (tr7Var3 == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            r1.setClickable(z3);
                            if (kg3.m6297t(h38Var4)) {
                                c0931z5.m12857a(new C0746u2(16, c0191f2.f8731a));
                            }
                        }
                        r1.setLongClickable(false);
                        c0191f3 = (C0191f2) jt4.m5863k(c38Var3, b38.f2017c);
                        if (c0191f3 != null) {
                            r1.setLongClickable(true);
                            if (kg3.m6297t(h38Var4)) {
                                c0931z5.m12857a(new C0746u2(32, c0191f3.f8731a));
                            }
                        }
                        c0191f4 = (C0191f2) jt4.m5863k(c38Var3, b38.f2031q);
                        if (c0191f4 != null) {
                            c0931z5.m12857a(new C0746u2(16384, c0191f4.f8731a));
                        }
                        if (kg3.m6297t(h38Var4)) {
                            c0191f10 = (C0191f2) jt4.m5863k(c38Var3, b38.f2025k);
                            if (c0191f10 != null) {
                                c0931z5.m12857a(new C0746u2(2097152, c0191f10.f8731a));
                            }
                            c0191f11 = (C0191f2) jt4.m5863k(c38Var3, b38.f2030p);
                            if (c0191f11 != null) {
                                c0931z5.m12857a(new C0746u2(android.R.id.accessibilityActionImeEnter, c0191f11.f8731a));
                            }
                            c0191f12 = (C0191f2) jt4.m5863k(c38Var3, b38.f2032r);
                            if (c0191f12 != null) {
                                c0931z5.m12857a(new C0746u2(65536, c0191f12.f8731a));
                            }
                            c0191f13 = (C0191f2) jt4.m5863k(c38Var3, b38.f2033s);
                            if (c0191f13 != null) {
                                primaryClipDescription = ((d65) viewTreeObserverOnGlobalLayoutListenerC0429lj2.getClipboardManager()).m2256k().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    c0931z5.m12857a(new C0746u2(32768, c0191f13.f8731a));
                                }
                            }
                        }
                        strM9838o = ViewOnAttachStateChangeListenerC0689sj.m9838o(h38Var4);
                        if (strM9838o != null) {
                            r2.setTextSelection(r13.m9859m(h38Var4), r13.m9858l(h38Var4));
                            c0191f9 = (C0191f2) jt4.m5863k(c38Var3, b38.f2024j);
                            if (c0191f9 != null) {
                                r5 = c0191f9.f8731a;
                            } else {
                                r5 = c0931z3;
                            }
                            c0931z5.m12857a(new C0746u2(131072, r5));
                            r1.addAction(256);
                            r1.addAction(512);
                            r1.setMovementGranularities(11);
                            list3 = (List) jt4.m5863k(c38Var3, l38.f19071a);
                            if (list3 != null) {
                                M10252u = te4Var2.m10252u();
                                while (true) {
                                    if (M10252u == 0) {
                                        M10252u = c0931z3;
                                        break;
                                    }
                                    c38VarM10254w2 = M10252u.m10254w();
                                    if (c38VarM10254w2 == null) {
                                    }
                                    M10252u = M10252u.m10252u();
                                }
                                if (M10252u == 0) {
                                    r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                                } else {
                                    c38VarM10254w = M10252u.m10254w();
                                    if (c38VarM10254w != null) {
                                        objM12116g19 = c38VarM10254w.f3627i.m12116g(l38.f19082l);
                                        if (objM12116g19 == null) {
                                            objM12116g19 = c0931z3;
                                        }
                                        zM12812k = z14.m12812k(objM12116g19, Boolean.TRUE);
                                    } else {
                                        zM12812k = false;
                                    }
                                    if (zM12812k) {
                                        r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                                    }
                                }
                            } else {
                                M10252u = te4Var2.m10252u();
                                while (true) {
                                    if (M10252u == 0) {
                                        M10252u = c0931z3;
                                        break;
                                    }
                                    c38VarM10254w2 = M10252u.m10254w();
                                    if (c38VarM10254w2 == null) {
                                    }
                                    M10252u = M10252u.m10252u();
                                }
                                if (M10252u == 0) {
                                    r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                                } else {
                                    c38VarM10254w = M10252u.m10254w();
                                    if (c38VarM10254w != null) {
                                        objM12116g19 = c38VarM10254w.f3627i.m12116g(l38.f19082l);
                                        if (objM12116g19 == null) {
                                            objM12116g19 = c0931z3;
                                        }
                                        zM12812k = z14.m12812k(objM12116g19, Boolean.TRUE);
                                    } else {
                                        zM12812k = false;
                                    }
                                    if (zM12812k) {
                                        r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceM12860e = c0931z5.m12860e();
                        if (charSequenceM12860e != null) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (xe5Var.m12112c(l38.f19052A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (xe5Var.m12112c(l38.f19070S)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        r2.setAvailableExtraData(arrayList);
                        da7Var = (da7) jt4.m5863k(c38Var3, l38.f19073c);
                        if (da7Var != null) {
                            f = da7Var.f5781a;
                            fb1Var = da7Var.f5782b;
                            n38Var4 = b38.f2023i;
                            if (xe5Var.m12112c(n38Var4)) {
                                c0931z5.m12862g("android.widget.SeekBar");
                            } else {
                                c0931z5.m12862g("android.widget.ProgressBar");
                            }
                            if (da7Var != da7.f5780d) {
                                r2.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, fb1Var.f9141a, fb1Var.f9142b, f));
                            }
                            if (xe5Var.m12112c(n38Var4)) {
                                f2 = fb1Var.f9142b;
                                f3 = fb1Var.f9141a;
                                if (f2 < f3) {
                                    f2 = f3;
                                }
                                if (f < f2) {
                                    c0931z5.m12857a(C0746u2.f34982e);
                                }
                                f4 = fb1Var.f9142b;
                                if (f3 > f4) {
                                    f3 = f4;
                                }
                                if (f > f3) {
                                    c0931z5.m12857a(C0746u2.f34983f);
                                }
                            }
                        }
                        if (kg3.m6297t(h38Var4)) {
                            c0931z5.m12857a(new C0746u2(android.R.id.accessibilityActionSetProgress, c0191f8.f8731a));
                        }
                        e65.m2779L(c0931z5, h38Var4);
                        objM12116g11 = h38Var4.m4372k().f3627i.m12116g(l38.f19077g);
                        if (objM12116g11 == null) {
                            objM12116g11 = c0931z3;
                        }
                        if (objM12116g11 == null) {
                            h38VarM4373l3 = h38Var4.m4373l();
                            if (h38VarM4373l3 != null) {
                                objM12116g16 = h38VarM4373l3.m4372k().f3627i.m12116g(l38.f19075e);
                                if (objM12116g16 == null) {
                                    objM12116g16 = c0931z3;
                                }
                                if (objM12116g16 != null) {
                                    objM12116g17 = h38VarM4373l3.m4372k().f3627i.m12116g(l38.f19076f);
                                    if (objM12116g17 == null) {
                                        objM12116g17 = c0931z3;
                                    }
                                    ub1Var = (ub1) objM12116g17;
                                    if (ub1Var != null) {
                                        if (h38Var4.m4372k().f3627i.m12112c(l38.f19062K)) {
                                            arrayList3 = new ArrayList();
                                            listM4371i2 = h38VarM4373l3.m4371i((4 & 1) != 0 ? !h38VarM4373l3.f12122b : false, (4 & 2) == 0);
                                            size6 = listM4371i2.size();
                                            i20 = 0;
                                            for (i19 = 0; i19 < size6; i19++) {
                                                h38Var = (h38) listM4371i2.get(i19);
                                                if (h38Var.m4372k().f3627i.m12112c(l38.f19062K)) {
                                                    arrayList3.add(h38Var);
                                                    if (h38Var.f12123c.m10253v() < h38Var4.f12123c.m10253v()) {
                                                        i20++;
                                                    }
                                                }
                                            }
                                            if (!arrayList3.isEmpty()) {
                                                zM2789m = e65.m2789m(arrayList3);
                                                if (zM2789m) {
                                                    i21 = 0;
                                                } else {
                                                    i21 = i20;
                                                }
                                                if (zM2789m) {
                                                    i22 = i20;
                                                } else {
                                                    i22 = 0;
                                                }
                                                objM12116g18 = h38Var4.m4372k().f3627i.m12116g(l38.f19062K);
                                                if (objM12116g18 == null) {
                                                    objM12116g18 = Boolean.FALSE;
                                                }
                                                r1.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i21, 1, i22, 1, false, ((Boolean) objM12116g18).booleanValue()));
                                            }
                                        }
                                    } else if (h38Var4.m4372k().f3627i.m12112c(l38.f19062K)) {
                                        arrayList3 = new ArrayList();
                                        listM4371i2 = h38VarM4373l3.m4371i((4 & 1) != 0 ? !h38VarM4373l3.f12122b : false, (4 & 2) == 0);
                                        size6 = listM4371i2.size();
                                        i20 = 0;
                                        while (i19 < size6) {
                                            h38Var = (h38) listM4371i2.get(i19);
                                            if (h38Var.m4372k().f3627i.m12112c(l38.f19062K)) {
                                                arrayList3.add(h38Var);
                                                if (h38Var.f12123c.m10253v() < h38Var4.f12123c.m10253v()) {
                                                    i20++;
                                                }
                                            }
                                        }
                                        if (!arrayList3.isEmpty()) {
                                            zM2789m = e65.m2789m(arrayList3);
                                            if (zM2789m) {
                                                i21 = 0;
                                            } else {
                                                i21 = i20;
                                            }
                                            if (zM2789m) {
                                                i22 = i20;
                                            } else {
                                                i22 = 0;
                                            }
                                            objM12116g18 = h38Var4.m4372k().f3627i.m12116g(l38.f19062K);
                                            if (objM12116g18 == null) {
                                                objM12116g18 = Boolean.FALSE;
                                            }
                                            r1.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i21, 1, i22, 1, false, ((Boolean) objM12116g18).booleanValue()));
                                        }
                                    }
                                }
                            }
                        } else {
                            px7.m8567c();
                        }
                        ux7Var = (ux7) jt4.m5863k(c38Var3, l38.f19092v);
                        C0191f2 c0191f16 = (C0191f2) jt4.m5863k(c38Var3, b38.f2018d);
                        if (ux7Var != null) {
                            objM12116g14 = h38Var4.m4372k().f3627i.m12116g(l38.f19076f);
                            if (objM12116g14 == null) {
                                objM12116g14 = c0931z3;
                            }
                            if (objM12116g14 == null) {
                                objM12116g15 = h38Var4.m4372k().f3627i.m12116g(l38.f19075e);
                                if (objM12116g15 == null) {
                                    objM12116g15 = c0931z3;
                                }
                                if (objM12116g15 == null) {
                                    c0931z5.m12862g("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) ux7Var.f36262b.mo240b()).floatValue() > 0.0f) {
                                r1.setScrollable(true);
                            }
                            if (kg3.m6297t(h38Var4)) {
                                zM9841u = ViewOnAttachStateChangeListenerC0689sj.m9841u(ux7Var);
                                ce4Var = ce4.f4131j;
                                if (zM9841u) {
                                    c0931z5.m12857a(C0746u2.f34982e);
                                    te4Var = te4Var2;
                                    if (te4Var.f33822H == ce4Var) {
                                        c0746u3 = C0746u2.f34985h;
                                    } else {
                                        c0746u3 = C0746u2.f34987j;
                                    }
                                    c0931z5.m12857a(c0746u3);
                                } else {
                                    te4Var = te4Var2;
                                }
                                if (ViewOnAttachStateChangeListenerC0689sj.m9840t(ux7Var)) {
                                    c0931z5.m12857a(C0746u2.f34983f);
                                    if (te4Var.f33822H == ce4Var) {
                                        c0746u2 = C0746u2.f34987j;
                                    } else {
                                        c0746u2 = C0746u2.f34985h;
                                    }
                                    c0931z5.m12857a(c0746u2);
                                }
                            }
                        }
                        ux7Var2 = (ux7) jt4.m5863k(c38Var3, l38.f19093w);
                        if (ux7Var2 != null) {
                            objM12116g12 = h38Var4.m4372k().f3627i.m12116g(l38.f19076f);
                            if (objM12116g12 == null) {
                                objM12116g12 = c0931z3;
                            }
                            if (objM12116g12 == null) {
                                objM12116g13 = h38Var4.m4372k().f3627i.m12116g(l38.f19075e);
                                if (objM12116g13 == null) {
                                    objM12116g13 = c0931z3;
                                }
                                if (objM12116g13 == null) {
                                    c0931z5.m12862g("android.widget.ScrollView");
                                }
                            }
                            if (((Number) ux7Var2.f36262b.mo240b()).floatValue() > 0.0f) {
                                r1.setScrollable(true);
                            }
                            if (kg3.m6297t(h38Var4)) {
                                if (ViewOnAttachStateChangeListenerC0689sj.m9841u(ux7Var2)) {
                                    c0931z5.m12857a(C0746u2.f34982e);
                                    c0931z5.m12857a(C0746u2.f34986i);
                                }
                                if (ViewOnAttachStateChangeListenerC0689sj.m9840t(ux7Var2)) {
                                    c0931z5.m12857a(C0746u2.f34983f);
                                    c0931z5.m12857a(C0746u2.f34984g);
                                }
                            }
                        }
                        i8 = Build.VERSION.SDK_INT;
                        if (i8 >= 29) {
                            kf2.m6227g(c0931z5, h38Var4);
                        }
                        charSequence = (CharSequence) jt4.m5863k(c38Var3, l38.f19074d);
                        if (i8 >= 28) {
                            r1.setPaneTitle(charSequence);
                        } else {
                            r1.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                        }
                        if (kg3.m6297t(h38Var4)) {
                            c0191f5 = (C0191f2) jt4.m5863k(c38Var3, b38.f2034t);
                            if (c0191f5 != null) {
                                c0931z5.m12857a(new C0746u2(262144, c0191f5.f8731a));
                            }
                            c0191f6 = (C0191f2) jt4.m5863k(c38Var3, b38.f2035u);
                            if (c0191f6 != null) {
                                c0931z5.m12857a(new C0746u2(524288, c0191f6.f8731a));
                            }
                            c0191f7 = (C0191f2) jt4.m5863k(c38Var3, b38.f2036v);
                            if (c0191f7 != null) {
                                c0931z5.m12857a(new C0746u2(1048576, c0191f7.f8731a));
                            }
                            n38Var3 = b38.f2038x;
                            if (xe5Var.m12112c(n38Var3)) {
                                list2 = (List) c38Var3.m1517f(n38Var3);
                                size2 = list2.size();
                                be5Var2 = be5Var;
                                i9 = be5Var2.f2555b;
                                if (size2 < i9) {
                                    fr2.m3619r(tc5.m10168k(i9, "Can't have more than ", " custom actions for one widget"));
                                    return c0931z3;
                                }
                                i10 = 0;
                                jf8Var3 = new jf8(0);
                                le5VarM535a = ap5.m535a();
                                jf8Var4 = jf8Var2;
                                if (jf8Var4.f16167i) {
                                    j15.m5456l(jf8Var4);
                                }
                                if (j15.m5451g(jf8Var4.f16170l, i7, jf8Var4.f16168j) >= 0) {
                                    le5Var = (le5) j15.m5455k(jf8Var4, i7);
                                    be5Var3 = new be5();
                                    iArr = be5Var2.f2554a;
                                    for (i12 = be5Var2.f2555b; i10 < i12; i12 = i12) {
                                        be5Var3.m1122a(iArr[i10]);
                                        i10++;
                                    }
                                    arrayList2 = new ArrayList();
                                    size4 = list2.size();
                                    i13 = 0;
                                    while (i13 < size4) {
                                        int i418 = size4;
                                        iu1Var = (iu1) list2.get(i13);
                                        le5Var.getClass();
                                        int i419 = i13;
                                        str3 = iu1Var.f15216a;
                                        if (le5Var.m6779d(str3) >= 0) {
                                            iM6780e = le5Var.m6780e(str3);
                                            jf8Var3.m5693d(iM6780e, str3);
                                            le5VarM535a.m6783h(iM6780e, str3);
                                            iArr2 = be5Var3.f2554a;
                                            i15 = be5Var3.f2555b;
                                            i16 = 0;
                                            while (true) {
                                                if (i16 < i15) {
                                                    i17 = -1;
                                                    break;
                                                }
                                                i18 = i16;
                                                if (iM6780e == iArr2[i18]) {
                                                    i17 = i18;
                                                    break;
                                                }
                                                i16 = i18 + 1;
                                            }
                                            if (i17 >= 0) {
                                                be5Var3.m1126e(i17);
                                            }
                                            c0931z5.m12857a(new C0746u2(iM6780e, str3));
                                        } else {
                                            arrayList2.add(iu1Var);
                                        }
                                        i13 = i419 + 1;
                                        size4 = i418;
                                        le5Var = le5Var;
                                        c38Var3 = c38Var3;
                                    }
                                    c38Var4 = c38Var3;
                                    size5 = arrayList2.size();
                                    for (i14 = 0; i14 < size5; i14++) {
                                        iu1 iu1Var6 = (iu1) arrayList2.get(i14);
                                        int iM1124c5 = be5Var3.m1124c(i14);
                                        String str10 = iu1Var6.f15216a;
                                        jf8Var3.m5693d(iM1124c5, str10);
                                        le5VarM535a.m6783h(iM1124c5, str10);
                                        c0931z5.m12857a(new C0746u2(iM1124c5, str10));
                                    }
                                } else {
                                    c38Var4 = c38Var3;
                                    size3 = list2.size();
                                    for (i11 = 0; i11 < size3; i11++) {
                                        iu1 iu1Var7 = (iu1) list2.get(i11);
                                        int iM1124c6 = be5Var2.m1124c(i11);
                                        String str11 = iu1Var7.f15216a;
                                        jf8Var3.m5693d(iM1124c6, str11);
                                        le5VarM535a.m6783h(iM1124c6, str11);
                                        c0931z5.m12857a(new C0746u2(iM1124c6, str11));
                                    }
                                }
                                r13.f32421z.m5693d(i7, jf8Var3);
                                jf8Var4.m5693d(i7, le5VarM535a);
                            } else {
                                c38Var4 = c38Var3;
                            }
                        } else {
                            c38Var4 = c38Var3;
                        }
                        zM6269D = kg3.m6269D(h38Var4, resources);
                        if (Build.VERSION.SDK_INT >= 28) {
                            r1.setScreenReaderFocusable(zM6269D);
                        } else {
                            c0931z5.m12861f(1, zM6269D);
                        }
                        iM262d = r13.f32395J.m262d(i7);
                        if (iM262d != -1) {
                            abstractC0179erM1327A2 = bv4.m1327A(viewTreeObserverOnGlobalLayoutListenerC0429lj2.getAndroidViewsHandler$ui(), iM262d);
                            if (abstractC0179erM1327A2 != null) {
                                r1.setTraversalBefore(abstractC0179erM1327A2);
                                viewTreeObserverOnGlobalLayoutListenerC0429lj = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
                            } else {
                                viewTreeObserverOnGlobalLayoutListenerC0429lj = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
                                r1.setTraversalBefore(viewTreeObserverOnGlobalLayoutListenerC0429lj, iM262d);
                            }
                            ?? r8 = c0931z3;
                            r13.m9851e(i7, c0931z5, r13.f32397L, r8);
                            r4 = r8;
                        } else {
                            r4 = c0931z3;
                            viewTreeObserverOnGlobalLayoutListenerC0429lj = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
                        }
                        iM262d2 = r13.f32396K.m262d(i7);
                        if (iM262d2 != -1) {
                            r1.setTraversalAfter(abstractC0179erM1327A);
                            r13.m9851e(i7, c0931z5, r13.f32398M, r4);
                        }
                        str2 = (String) jt4.m5863k(c38Var4, C0823w5.f38218m);
                        if (str2 != null) {
                            c0931z5.m12862g(str2);
                        }
                        c0931z6 = c0931z5;
                        r14 = r13;
                    } else {
                        viewOnAttachStateChangeListenerC0689sj = viewOnAttachStateChangeListenerC0689sj2;
                    }
                    r13 = viewOnAttachStateChangeListenerC0689sj;
                    r1.setVisibleToUser(!C0860x5.m11834C(h38Var4));
                    if (h38Var4.m4375n()) {
                        h38VarM4373l2 = h38Var4.m4373l();
                        h38VarM4373l2.getClass();
                    } else {
                        h38VarM4373l2 = h38Var4;
                    }
                    if (h38VarM4373l2.m4374m().m10736j()) {
                        r1.setVisibleToUser(false);
                    }
                    objM12116g10 = xe5Var.m12116g(l38.f19081k);
                    if (objM12116g10 == null) {
                        objM12116g10 = c0931z3;
                    }
                    mr4Var = (mr4) objM12116g10;
                    if (mr4Var != null) {
                        z4 = mr4Var.f22667a;
                        if (z4) {
                            i23 = 1;
                        } else {
                            i23 = 1;
                        }
                        r2.setLiveRegion(i23);
                    }
                    r1.setClickable(false);
                    c0191f2 = (C0191f2) jt4.m5863k(c38Var3, b38.f2016b);
                    if (c0191f2 != null) {
                        boolean zM12812k7 = z14.m12812k(jt4.m5863k(c38Var3, l38.f19062K), bool2);
                        if (tr7Var3 == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        r1.setClickable(z3);
                        if (kg3.m6297t(h38Var4)) {
                            c0931z5.m12857a(new C0746u2(16, c0191f2.f8731a));
                        }
                    }
                    r1.setLongClickable(false);
                    c0191f3 = (C0191f2) jt4.m5863k(c38Var3, b38.f2017c);
                    if (c0191f3 != null) {
                        r1.setLongClickable(true);
                        if (kg3.m6297t(h38Var4)) {
                            c0931z5.m12857a(new C0746u2(32, c0191f3.f8731a));
                        }
                    }
                    c0191f4 = (C0191f2) jt4.m5863k(c38Var3, b38.f2031q);
                    if (c0191f4 != null) {
                        c0931z5.m12857a(new C0746u2(16384, c0191f4.f8731a));
                    }
                    if (kg3.m6297t(h38Var4)) {
                        c0191f10 = (C0191f2) jt4.m5863k(c38Var3, b38.f2025k);
                        if (c0191f10 != null) {
                            c0931z5.m12857a(new C0746u2(2097152, c0191f10.f8731a));
                        }
                        c0191f11 = (C0191f2) jt4.m5863k(c38Var3, b38.f2030p);
                        if (c0191f11 != null) {
                            c0931z5.m12857a(new C0746u2(android.R.id.accessibilityActionImeEnter, c0191f11.f8731a));
                        }
                        c0191f12 = (C0191f2) jt4.m5863k(c38Var3, b38.f2032r);
                        if (c0191f12 != null) {
                            c0931z5.m12857a(new C0746u2(65536, c0191f12.f8731a));
                        }
                        c0191f13 = (C0191f2) jt4.m5863k(c38Var3, b38.f2033s);
                        if (c0191f13 != null) {
                            primaryClipDescription = ((d65) viewTreeObserverOnGlobalLayoutListenerC0429lj2.getClipboardManager()).m2256k().getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                c0931z5.m12857a(new C0746u2(32768, c0191f13.f8731a));
                            }
                        }
                    }
                    strM9838o = ViewOnAttachStateChangeListenerC0689sj.m9838o(h38Var4);
                    if (strM9838o != null) {
                        r2.setTextSelection(r13.m9859m(h38Var4), r13.m9858l(h38Var4));
                        c0191f9 = (C0191f2) jt4.m5863k(c38Var3, b38.f2024j);
                        if (c0191f9 != null) {
                            r5 = c0191f9.f8731a;
                        } else {
                            r5 = c0931z3;
                        }
                        c0931z5.m12857a(new C0746u2(131072, r5));
                        r1.addAction(256);
                        r1.addAction(512);
                        r1.setMovementGranularities(11);
                        list3 = (List) jt4.m5863k(c38Var3, l38.f19071a);
                        if (list3 != null) {
                            M10252u = te4Var2.m10252u();
                            while (true) {
                                if (M10252u == 0) {
                                    M10252u = c0931z3;
                                    break;
                                }
                                c38VarM10254w2 = M10252u.m10254w();
                                if (c38VarM10254w2 == null) {
                                }
                                M10252u = M10252u.m10252u();
                            }
                            if (M10252u == 0) {
                                r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                            } else {
                                c38VarM10254w = M10252u.m10254w();
                                if (c38VarM10254w != null) {
                                    objM12116g19 = c38VarM10254w.f3627i.m12116g(l38.f19082l);
                                    if (objM12116g19 == null) {
                                        objM12116g19 = c0931z3;
                                    }
                                    zM12812k = z14.m12812k(objM12116g19, Boolean.TRUE);
                                } else {
                                    zM12812k = false;
                                }
                                if (zM12812k) {
                                    r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                                }
                            }
                        } else {
                            M10252u = te4Var2.m10252u();
                            while (true) {
                                if (M10252u == 0) {
                                    M10252u = c0931z3;
                                    break;
                                }
                                c38VarM10254w2 = M10252u.m10254w();
                                if (c38VarM10254w2 == null) {
                                }
                                M10252u = M10252u.m10252u();
                            }
                            if (M10252u == 0) {
                                r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                            } else {
                                c38VarM10254w = M10252u.m10254w();
                                if (c38VarM10254w != null) {
                                    objM12116g19 = c38VarM10254w.f3627i.m12116g(l38.f19082l);
                                    if (objM12116g19 == null) {
                                        objM12116g19 = c0931z3;
                                    }
                                    zM12812k = z14.m12812k(objM12116g19, Boolean.TRUE);
                                } else {
                                    zM12812k = false;
                                }
                                if (zM12812k) {
                                    r1.setMovementGranularities(r2.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceM12860e = c0931z5.m12860e();
                    if (charSequenceM12860e != null) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (xe5Var.m12112c(l38.f19052A)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (xe5Var.m12112c(l38.f19070S)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    r2.setAvailableExtraData(arrayList);
                    da7Var = (da7) jt4.m5863k(c38Var3, l38.f19073c);
                    if (da7Var != null) {
                        f = da7Var.f5781a;
                        fb1Var = da7Var.f5782b;
                        n38Var4 = b38.f2023i;
                        if (xe5Var.m12112c(n38Var4)) {
                            c0931z5.m12862g("android.widget.SeekBar");
                        } else {
                            c0931z5.m12862g("android.widget.ProgressBar");
                        }
                        if (da7Var != da7.f5780d) {
                            r2.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, fb1Var.f9141a, fb1Var.f9142b, f));
                        }
                        if (xe5Var.m12112c(n38Var4)) {
                            f2 = fb1Var.f9142b;
                            f3 = fb1Var.f9141a;
                            if (f2 < f3) {
                                f2 = f3;
                            }
                            if (f < f2) {
                                c0931z5.m12857a(C0746u2.f34982e);
                            }
                            f4 = fb1Var.f9142b;
                            if (f3 > f4) {
                                f3 = f4;
                            }
                            if (f > f3) {
                                c0931z5.m12857a(C0746u2.f34983f);
                            }
                        }
                    }
                    if (kg3.m6297t(h38Var4)) {
                        c0931z5.m12857a(new C0746u2(android.R.id.accessibilityActionSetProgress, c0191f8.f8731a));
                    }
                    e65.m2779L(c0931z5, h38Var4);
                    objM12116g11 = h38Var4.m4372k().f3627i.m12116g(l38.f19077g);
                    if (objM12116g11 == null) {
                        objM12116g11 = c0931z3;
                    }
                    if (objM12116g11 == null) {
                        h38VarM4373l3 = h38Var4.m4373l();
                        if (h38VarM4373l3 != null) {
                            objM12116g16 = h38VarM4373l3.m4372k().f3627i.m12116g(l38.f19075e);
                            if (objM12116g16 == null) {
                                objM12116g16 = c0931z3;
                            }
                            if (objM12116g16 != null) {
                                objM12116g17 = h38VarM4373l3.m4372k().f3627i.m12116g(l38.f19076f);
                                if (objM12116g17 == null) {
                                    objM12116g17 = c0931z3;
                                }
                                ub1Var = (ub1) objM12116g17;
                                if (ub1Var != null) {
                                    if (h38Var4.m4372k().f3627i.m12112c(l38.f19062K)) {
                                        arrayList3 = new ArrayList();
                                        listM4371i2 = h38VarM4373l3.m4371i((4 & 1) != 0 ? !h38VarM4373l3.f12122b : false, (4 & 2) == 0);
                                        size6 = listM4371i2.size();
                                        i20 = 0;
                                        while (i19 < size6) {
                                            h38Var = (h38) listM4371i2.get(i19);
                                            if (h38Var.m4372k().f3627i.m12112c(l38.f19062K)) {
                                                arrayList3.add(h38Var);
                                                if (h38Var.f12123c.m10253v() < h38Var4.f12123c.m10253v()) {
                                                    i20++;
                                                }
                                            }
                                        }
                                        if (!arrayList3.isEmpty()) {
                                            zM2789m = e65.m2789m(arrayList3);
                                            if (zM2789m) {
                                                i21 = 0;
                                            } else {
                                                i21 = i20;
                                            }
                                            if (zM2789m) {
                                                i22 = i20;
                                            } else {
                                                i22 = 0;
                                            }
                                            objM12116g18 = h38Var4.m4372k().f3627i.m12116g(l38.f19062K);
                                            if (objM12116g18 == null) {
                                                objM12116g18 = Boolean.FALSE;
                                            }
                                            r1.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i21, 1, i22, 1, false, ((Boolean) objM12116g18).booleanValue()));
                                        }
                                    }
                                } else if (h38Var4.m4372k().f3627i.m12112c(l38.f19062K)) {
                                    arrayList3 = new ArrayList();
                                    listM4371i2 = h38VarM4373l3.m4371i((4 & 1) != 0 ? !h38VarM4373l3.f12122b : false, (4 & 2) == 0);
                                    size6 = listM4371i2.size();
                                    i20 = 0;
                                    while (i19 < size6) {
                                        h38Var = (h38) listM4371i2.get(i19);
                                        if (h38Var.m4372k().f3627i.m12112c(l38.f19062K)) {
                                            arrayList3.add(h38Var);
                                            if (h38Var.f12123c.m10253v() < h38Var4.f12123c.m10253v()) {
                                                i20++;
                                            }
                                        }
                                    }
                                    if (!arrayList3.isEmpty()) {
                                        zM2789m = e65.m2789m(arrayList3);
                                        if (zM2789m) {
                                            i21 = 0;
                                        } else {
                                            i21 = i20;
                                        }
                                        if (zM2789m) {
                                            i22 = i20;
                                        } else {
                                            i22 = 0;
                                        }
                                        objM12116g18 = h38Var4.m4372k().f3627i.m12116g(l38.f19062K);
                                        if (objM12116g18 == null) {
                                            objM12116g18 = Boolean.FALSE;
                                        }
                                        r1.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i21, 1, i22, 1, false, ((Boolean) objM12116g18).booleanValue()));
                                    }
                                }
                            }
                        }
                    } else {
                        px7.m8567c();
                    }
                    ux7Var = (ux7) jt4.m5863k(c38Var3, l38.f19092v);
                    C0191f2 c0191f17 = (C0191f2) jt4.m5863k(c38Var3, b38.f2018d);
                    if (ux7Var != null) {
                        objM12116g14 = h38Var4.m4372k().f3627i.m12116g(l38.f19076f);
                        if (objM12116g14 == null) {
                            objM12116g14 = c0931z3;
                        }
                        if (objM12116g14 == null) {
                            objM12116g15 = h38Var4.m4372k().f3627i.m12116g(l38.f19075e);
                            if (objM12116g15 == null) {
                                objM12116g15 = c0931z3;
                            }
                            if (objM12116g15 == null) {
                                c0931z5.m12862g("android.widget.HorizontalScrollView");
                            }
                        }
                        if (((Number) ux7Var.f36262b.mo240b()).floatValue() > 0.0f) {
                            r1.setScrollable(true);
                        }
                        if (kg3.m6297t(h38Var4)) {
                            zM9841u = ViewOnAttachStateChangeListenerC0689sj.m9841u(ux7Var);
                            ce4Var = ce4.f4131j;
                            if (zM9841u) {
                                c0931z5.m12857a(C0746u2.f34982e);
                                te4Var = te4Var2;
                                if (te4Var.f33822H == ce4Var) {
                                    c0746u3 = C0746u2.f34985h;
                                } else {
                                    c0746u3 = C0746u2.f34987j;
                                }
                                c0931z5.m12857a(c0746u3);
                            } else {
                                te4Var = te4Var2;
                            }
                            if (ViewOnAttachStateChangeListenerC0689sj.m9840t(ux7Var)) {
                                c0931z5.m12857a(C0746u2.f34983f);
                                if (te4Var.f33822H == ce4Var) {
                                    c0746u2 = C0746u2.f34987j;
                                } else {
                                    c0746u2 = C0746u2.f34985h;
                                }
                                c0931z5.m12857a(c0746u2);
                            }
                        }
                    }
                    ux7Var2 = (ux7) jt4.m5863k(c38Var3, l38.f19093w);
                    if (ux7Var2 != null) {
                        objM12116g12 = h38Var4.m4372k().f3627i.m12116g(l38.f19076f);
                        if (objM12116g12 == null) {
                            objM12116g12 = c0931z3;
                        }
                        if (objM12116g12 == null) {
                            objM12116g13 = h38Var4.m4372k().f3627i.m12116g(l38.f19075e);
                            if (objM12116g13 == null) {
                                objM12116g13 = c0931z3;
                            }
                            if (objM12116g13 == null) {
                                c0931z5.m12862g("android.widget.ScrollView");
                            }
                        }
                        if (((Number) ux7Var2.f36262b.mo240b()).floatValue() > 0.0f) {
                            r1.setScrollable(true);
                        }
                        if (kg3.m6297t(h38Var4)) {
                            if (ViewOnAttachStateChangeListenerC0689sj.m9841u(ux7Var2)) {
                                c0931z5.m12857a(C0746u2.f34982e);
                                c0931z5.m12857a(C0746u2.f34986i);
                            }
                            if (ViewOnAttachStateChangeListenerC0689sj.m9840t(ux7Var2)) {
                                c0931z5.m12857a(C0746u2.f34983f);
                                c0931z5.m12857a(C0746u2.f34984g);
                            }
                        }
                    }
                    i8 = Build.VERSION.SDK_INT;
                    if (i8 >= 29) {
                        kf2.m6227g(c0931z5, h38Var4);
                    }
                    charSequence = (CharSequence) jt4.m5863k(c38Var3, l38.f19074d);
                    if (i8 >= 28) {
                        r1.setPaneTitle(charSequence);
                    } else {
                        r1.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                    }
                    if (kg3.m6297t(h38Var4)) {
                        c38Var4 = c38Var3;
                    } else {
                        c0191f5 = (C0191f2) jt4.m5863k(c38Var3, b38.f2034t);
                        if (c0191f5 != null) {
                            c0931z5.m12857a(new C0746u2(262144, c0191f5.f8731a));
                        }
                        c0191f6 = (C0191f2) jt4.m5863k(c38Var3, b38.f2035u);
                        if (c0191f6 != null) {
                            c0931z5.m12857a(new C0746u2(524288, c0191f6.f8731a));
                        }
                        c0191f7 = (C0191f2) jt4.m5863k(c38Var3, b38.f2036v);
                        if (c0191f7 != null) {
                            c0931z5.m12857a(new C0746u2(1048576, c0191f7.f8731a));
                        }
                        n38Var3 = b38.f2038x;
                        if (xe5Var.m12112c(n38Var3)) {
                            list2 = (List) c38Var3.m1517f(n38Var3);
                            size2 = list2.size();
                            be5Var2 = be5Var;
                            i9 = be5Var2.f2555b;
                            if (size2 < i9) {
                                fr2.m3619r(tc5.m10168k(i9, "Can't have more than ", " custom actions for one widget"));
                                return c0931z3;
                            }
                            i10 = 0;
                            jf8Var3 = new jf8(0);
                            le5VarM535a = ap5.m535a();
                            jf8Var4 = jf8Var2;
                            if (jf8Var4.f16167i) {
                                j15.m5456l(jf8Var4);
                            }
                            if (j15.m5451g(jf8Var4.f16170l, i7, jf8Var4.f16168j) >= 0) {
                                le5Var = (le5) j15.m5455k(jf8Var4, i7);
                                be5Var3 = new be5();
                                iArr = be5Var2.f2554a;
                                while (i10 < i12) {
                                    be5Var3.m1122a(iArr[i10]);
                                    i10++;
                                }
                                arrayList2 = new ArrayList();
                                size4 = list2.size();
                                i13 = 0;
                                while (i13 < size4) {
                                    int i4110 = size4;
                                    iu1Var = (iu1) list2.get(i13);
                                    le5Var.getClass();
                                    int i4111 = i13;
                                    str3 = iu1Var.f15216a;
                                    if (le5Var.m6779d(str3) >= 0) {
                                        iM6780e = le5Var.m6780e(str3);
                                        jf8Var3.m5693d(iM6780e, str3);
                                        le5VarM535a.m6783h(iM6780e, str3);
                                        iArr2 = be5Var3.f2554a;
                                        i15 = be5Var3.f2555b;
                                        i16 = 0;
                                        while (true) {
                                            if (i16 < i15) {
                                                i17 = -1;
                                                break;
                                            }
                                            i18 = i16;
                                            if (iM6780e == iArr2[i18]) {
                                                i17 = i18;
                                                break;
                                            }
                                            i16 = i18 + 1;
                                        }
                                        if (i17 >= 0) {
                                            be5Var3.m1126e(i17);
                                        }
                                        c0931z5.m12857a(new C0746u2(iM6780e, str3));
                                    } else {
                                        arrayList2.add(iu1Var);
                                    }
                                    i13 = i4111 + 1;
                                    size4 = i4110;
                                    le5Var = le5Var;
                                    c38Var3 = c38Var3;
                                }
                                c38Var4 = c38Var3;
                                size5 = arrayList2.size();
                                while (i14 < size5) {
                                    iu1 iu1Var8 = (iu1) arrayList2.get(i14);
                                    int iM1124c7 = be5Var3.m1124c(i14);
                                    String str12 = iu1Var8.f15216a;
                                    jf8Var3.m5693d(iM1124c7, str12);
                                    le5VarM535a.m6783h(iM1124c7, str12);
                                    c0931z5.m12857a(new C0746u2(iM1124c7, str12));
                                }
                            } else {
                                c38Var4 = c38Var3;
                                size3 = list2.size();
                                while (i11 < size3) {
                                    iu1 iu1Var9 = (iu1) list2.get(i11);
                                    int iM1124c8 = be5Var2.m1124c(i11);
                                    String str13 = iu1Var9.f15216a;
                                    jf8Var3.m5693d(iM1124c8, str13);
                                    le5VarM535a.m6783h(iM1124c8, str13);
                                    c0931z5.m12857a(new C0746u2(iM1124c8, str13));
                                }
                            }
                            r13.f32421z.m5693d(i7, jf8Var3);
                            jf8Var4.m5693d(i7, le5VarM535a);
                        } else {
                            c38Var4 = c38Var3;
                        }
                    }
                    zM6269D = kg3.m6269D(h38Var4, resources);
                    if (Build.VERSION.SDK_INT >= 28) {
                        r1.setScreenReaderFocusable(zM6269D);
                    } else {
                        c0931z5.m12861f(1, zM6269D);
                    }
                    iM262d = r13.f32395J.m262d(i7);
                    if (iM262d != -1) {
                        abstractC0179erM1327A2 = bv4.m1327A(viewTreeObserverOnGlobalLayoutListenerC0429lj2.getAndroidViewsHandler$ui(), iM262d);
                        if (abstractC0179erM1327A2 != null) {
                            r1.setTraversalBefore(abstractC0179erM1327A2);
                            viewTreeObserverOnGlobalLayoutListenerC0429lj = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
                        } else {
                            viewTreeObserverOnGlobalLayoutListenerC0429lj = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
                            r1.setTraversalBefore(viewTreeObserverOnGlobalLayoutListenerC0429lj, iM262d);
                        }
                        ?? r9 = c0931z3;
                        r13.m9851e(i7, c0931z5, r13.f32397L, r9);
                        r4 = r9;
                    } else {
                        r4 = c0931z3;
                        viewTreeObserverOnGlobalLayoutListenerC0429lj = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
                    }
                    iM262d2 = r13.f32396K.m262d(i7);
                    if (iM262d2 != -1) {
                        r1.setTraversalAfter(abstractC0179erM1327A);
                        r13.m9851e(i7, c0931z5, r13.f32398M, r4);
                    }
                    str2 = (String) jt4.m5863k(c38Var4, C0823w5.f38218m);
                    if (str2 != null) {
                        c0931z5.m12862g(str2);
                    }
                    c0931z6 = c0931z5;
                    r14 = r13;
                } else {
                    r14 = viewOnAttachStateChangeListenerC0689sj2;
                    i7 = i;
                    c0931z6 = null;
                }
            }
        }
        if (r14.f32418w) {
            if (i7 == r14.f32414s) {
                r14.f32416u = c0931z6;
            }
            if (i7 == r14.f32415t) {
                r14.f32417v = c0931z6;
            }
        }
        return c0931z6;
    }

    @Override // p000.ct7
    /* JADX INFO: renamed from: m */
    public final C0931z2 mo2121m(int i) {
        ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj = this.f25514n;
        if (i != 1) {
            if (i == 2) {
                return mo2120l(viewOnAttachStateChangeListenerC0689sj.f32414s);
            }
            fr2.m3618q(ov6.m8185m(i, "Unknown focus type: "));
            return null;
        }
        int i2 = viewOnAttachStateChangeListenerC0689sj.f32415t;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return mo2120l(i2);
    }

    /* JADX WARN: Code duplicated, block: B:153:0x025f  */
    /* JADX WARN: Code duplicated, block: B:519:0x074a  */
    /* JADX WARN: Code duplicated, block: B:541:0x07c7  */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x01ae, code lost:
    
        r1 = null;
     */
    @Override // p000.ct7
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo2126s(int r23, int r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instruction units count: 2244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0540oj.mo2126s(int, int, android.os.Bundle):boolean");
    }
}
