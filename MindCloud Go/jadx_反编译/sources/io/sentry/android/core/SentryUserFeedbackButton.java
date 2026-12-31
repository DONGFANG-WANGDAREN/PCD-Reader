package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class SentryUserFeedbackButton extends Button {
    private View.OnClickListener delegate;

    public SentryUserFeedbackButton(Context context) throws Exception {
        super(context);
        init(context, null, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SetTextI18n"})
    private void init(Context context, AttributeSet attributeSet, int i4, int i5) throws Exception {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SentryUserFeedbackButton, i4, i5);
        boolean z4 = false;
        try {
            float f3 = context.getResources().getDisplayMetrics().density;
            float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.SentryUserFeedbackButton_android_drawablePadding, -1.0f);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SentryUserFeedbackButton_android_drawableStart, -1);
            boolean z5 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SentryUserFeedbackButton_android_textAllCaps, false);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SentryUserFeedbackButton_android_background, -1);
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.SentryUserFeedbackButton_android_padding, -1.0f);
            int color = typedArrayObtainStyledAttributes.getColor(R.styleable.SentryUserFeedbackButton_android_textColor, -1);
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.SentryUserFeedbackButton_android_text);
            if (dimension == -1.0f) {
                setCompoundDrawablePadding((int) (4.0f * f3));
            }
            if (resourceId == -1) {
                setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.sentry_user_feedback_button_logo_24, 0, 0, 0);
            }
            setAllCaps(z5);
            if (resourceId2 == -1) {
                setBackgroundResource(R.drawable.sentry_oval_button_ripple_background);
            }
            if (dimension2 == -1.0f) {
                int i6 = (int) (f3 * 12.0f);
                setPadding(i6, i6, i6, i6);
            }
            if (color == -1) {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorForeground, typedValue, true);
                setTextColor(context.getResources().getColor(typedValue.resourceId, context.getTheme()));
            }
            if (string == null) {
                setText("Report a Bug");
            }
            if (typedArrayObtainStyledAttributes instanceof AutoCloseable) {
                typedArrayObtainStyledAttributes.close();
            } else if (typedArrayObtainStyledAttributes instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) typedArrayObtainStyledAttributes;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService.isTerminated())) {
                    executorService.shutdown();
                    while (!zIsTerminated2) {
                        try {
                            zIsTerminated2 = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z4) {
                                executorService.shutdownNow();
                                z4 = true;
                            }
                        }
                    }
                    if (z4) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else {
                typedArrayObtainStyledAttributes.recycle();
            }
            setOnClickListener(this.delegate);
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes == 0) {
                throw th;
            }
            try {
                if (typedArrayObtainStyledAttributes instanceof AutoCloseable) {
                    typedArrayObtainStyledAttributes.close();
                    throw th;
                }
                if (!(typedArrayObtainStyledAttributes instanceof ExecutorService)) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
                ExecutorService executorService2 = (ExecutorService) typedArrayObtainStyledAttributes;
                if (executorService2 == ForkJoinPool.commonPool() || (zIsTerminated = executorService2.isTerminated())) {
                    throw th;
                }
                executorService2.shutdown();
                while (!zIsTerminated) {
                    try {
                        zIsTerminated = executorService2.awaitTermination(1L, TimeUnit.DAYS);
                    } catch (InterruptedException unused2) {
                        if (!z4) {
                            executorService2.shutdownNow();
                            z4 = true;
                        }
                    }
                }
                if (!z4) {
                    throw th;
                }
                Thread.currentThread().interrupt();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnClickListener$0(View view) {
        new SentryUserFeedbackDialog.Builder(getContext()).create().show();
        View.OnClickListener onClickListener = this.delegate;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.delegate = onClickListener;
        super.setOnClickListener(new v(this, 0));
    }

    public SentryUserFeedbackButton(Context context, AttributeSet attributeSet) throws Exception {
        super(context, attributeSet);
        init(context, attributeSet, 0, 0);
    }

    public SentryUserFeedbackButton(Context context, AttributeSet attributeSet, int i4) throws Exception {
        super(context, attributeSet, i4);
        init(context, attributeSet, i4, 0);
    }

    public SentryUserFeedbackButton(Context context, AttributeSet attributeSet, int i4, int i5) throws Exception {
        super(context, attributeSet, i4, i5);
        init(context, attributeSet, i4, i5);
    }
}
