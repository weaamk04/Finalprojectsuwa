package com.example.afinal.custom;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.Gravity;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.example.afinal.R;

public class CustomContainerView extends FrameLayout {

    TextView textView;

    public CustomContainerView(Context context, AttributeSet attrs) {
        super(context, attrs);

        textView = new TextView(context);
        textView.setGravity(Gravity.CENTER);
        addView(textView);

        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.CustomContainerView);

            String name = a.getString(R.styleable.CustomContainerView_ccvName);
            int bgColor = a.getColor(
                    R.styleable.CustomContainerView_ccvBackgroundColor,
                    0xFFCCCCCC
            );

            textView.setText(name != null ? name : "not found");
            setBackgroundColor(bgColor);

            a.recycle();
        }
    }
}

