package p043lLi1LL.ILil.IL1Iii;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: Subscribe.java */
@Target({ElementType.METHOD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: l丨Li1LL.ILil.IL1Iii.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public @interface InterfaceC0166ILl {
    int priority() default 0;

    boolean sticky() default false;

    ThreadMode threadMode() default ThreadMode.POSTING;
}
