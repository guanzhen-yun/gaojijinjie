//package com.example.yilaizhuru;
//
//import android.app.Activity;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.EditText;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
//
//import java.util.List;
//
//import butterknife.BindString;
//import butterknife.BindView;
//import butterknife.ButterKnife;
//import butterknife.OnClick;
//
//public class ExampleActivity extends Activity {
//
//    @BindView(R.id.title) TextView title;
//    @BindView(R.id.subtitle) TextView subtitle;
//    @BindView(R.id.footer) TextView footer;
//
//    @BindView({R.id.first_name, R.id.middle_name, R.id.last_name})
//    List<EditText> nameViews;
//
//    @Override
//    protected void onCreate(@Nullable Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.simple_activity);
//        ButterKnife.bind(this);
//
//        ButterKnife.apply(nameViews, DISABLE);
//
//        ButterKnife.apply(nameViews, ENABLED, false);
//
//        ButterKnife.apply(nameViews, View.ALPHA, 0.0f);
//
//
//
//    }
//
//
//
//    static final ButterKnife.Action<View> DISABLE = new ButterKnife.Action<View>() {
//        @Override
//        public void apply(View view, int index) {
//            view.setEnabled(false);
//        }
//    };
//
//    static final ButterKnife.Setter<View, Boolean> ENABLED = new ButterKnife.Setter<View, Boolean>() {
//        @Override
//        public void set(@NonNull View view, Boolean value, int index) {
//            view.setEnabled(value);
//        }
//    };
//
//    @OnClick(R.id.submit)
//    public void submit(View view) {
//
//    }
//
//    @BindString(R.string.login_error)
//    String loginErrorMessage;
//
//}
