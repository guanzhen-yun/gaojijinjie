package com.test.androidanimation;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private ImageView ivPic;

    private boolean isStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ivPic = findViewById(R.id.iv_pic);
//        setFrameAnimByXml();
//        setFramAnimDrawable();
        setImageBg();
        ivPic.setOnClickListener(this);
    }

    private void setImageBg() {
        ivPic.setImageResource(R.drawable.common_loading_04);
    }

    private void setAlphaAnim() {
        AlphaAnimation anim = new AlphaAnimation(0, 1);
        anim.setDuration(1500);
        anim.setFillAfter(true);
        ivPic.startAnimation(anim);
    }

    private void setFrameAnimByXml() {
        ivPic.setImageResource(R.drawable.frame_anim);
    }

    private void setFramAnimDrawable() {
        AnimationDrawable animationDrawable = new AnimationDrawable();
        for (int i = 1; i < 4; i++) {
            int id = getResources().getIdentifier("common_loading_0" + i, "drawable", getPackageName());
            Drawable drawable = ContextCompat.getDrawable(this, id);
            animationDrawable.addFrame(drawable, 120);
        }
        ivPic.setImageDrawable(animationDrawable);
        animationDrawable.setOneShot(false);
    }


    @Override
    public void onClick(View v) {
//        playOrStopFrameAnim();
//        playAlphaAnim();
//        setAlphaAnim();
//        playScaleAnim();
//        setScaleAnim();
//        playTransAnim();
//        setTransAnim();
//        playRotateAnim();
//        setRotateAnim();
//        setValueAnimator();
        scaleYByObjectAnim();
    }

    private void scaleYByObjectAnim() {
        Animator anim = AnimatorInflater.loadAnimator(this, R.animator.scale);
        anim.setTarget(ivPic);
        anim.start();
    }

    private void setValueAnimator() {
        int curColor = getWindow().getStatusBarColor();
        int color = Color.RED;
        ValueAnimator colorAnimation = ValueAnimator.ofObject(new ArgbEvaluator(), curColor, color);
        colorAnimation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(@NonNull ValueAnimator animation) {
                getWindow().setStatusBarColor((Integer) animation.getAnimatedValue());
            }
        });
        colorAnimation.setDuration(1300).setStartDelay(0);
        colorAnimation.start();
    }

    private void setRotateAnim() {
        RotateAnimation anim = new RotateAnimation(0, -720,
                RotateAnimation.RELATIVE_TO_SELF, 0.5f,
                RotateAnimation.RELATIVE_TO_SELF, 0.5f);
        anim.setDuration(1000);
        anim.setFillAfter(true);
        ivPic.startAnimation(anim);
    }

    private void playRotateAnim() {
        ivPic.startAnimation(AnimationUtils.loadAnimation(this, R.anim.rotate_anim));
    }

    private void setTransAnim() {
        TranslateAnimation anim = new TranslateAnimation(Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, 2f, Animation.RELATIVE_TO_SELF, 0f, Animation.RELATIVE_TO_SELF, 2f);
        anim.setDuration(3000);
        anim.setFillAfter(true);
        ivPic.startAnimation(anim);
    }

    private void playTransAnim() {
        ivPic.startAnimation(AnimationUtils.loadAnimation(this, R.anim.translate_anim));
    }

    private void setScaleAnim() {
        ScaleAnimation anim = new ScaleAnimation(1.0f, 2.0f, 1.0f, 2.0f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        anim.setDuration(2000);
        anim.setFillAfter(true);
        ivPic.startAnimation(anim);
    }

    private void playScaleAnim() {
        ivPic.startAnimation(AnimationUtils.loadAnimation(this, R.anim.scale_anim));
    }

    private void playAlphaAnim() {
        ivPic.startAnimation(AnimationUtils.loadAnimation(this, R.anim.alpha_anim));
    }

    private void playOrStopFrameAnim() {
        AnimationDrawable animDrawable = (AnimationDrawable) ivPic.getDrawable();
        if (!isStart) {
            animDrawable.start();
        } else {
            animDrawable.stop();
        }
        isStart = !isStart;
    }
}