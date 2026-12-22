
package com.imran.bhai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;

public class MainActivity extends Activity {

    EditText numberInput;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(25, 35, 25, 25);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(15, 15, 25));

        TextView title = new TextView(this);
        title.setText("ɪᴍʀꫝɴ ʙʜꫝɪ");
        title.setTextSize(27);
        title.setTextColor(Color.RED);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("AI BIG / SMALL ANALYZER");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(16);
        subtitle.setGravity(Gravity.CENTER);

        numberInput = new EditText(this);
        numberInput.setHint("শেষের ৫টি সংখ্যা লিখুন");
        numberInput.setHintTextColor(Color.LTGRAY);
        numberInput.setTextColor(Color.WHITE);
        numberInput.setInputType(2);

        Button analyze = new Button(this);
        analyze.setText("ANALYZE");

        result = new TextView(this);
        result.setText("ফলাফল এখানে দেখাবে");
        result.setTextColor(Color.YELLOW);
        result.setTextSize(20);
        result.setGravity(Gravity.CENTER);

        analyze.setOnClickListener(v -> {
            String value = numberInput.getText().toString().trim();

            if (value.isEmpty()) {
                result.setText("আগে সংখ্যা লিখুন");
                return;
            }

            try {
                int number = Integer.parseInt(
                    value.substring(value.length() - 1)
                );

                if (number >= 5) {
                    result.setText("BIG");
                } else {
                    result.setText("SMALL");
                }

            } catch (Exception e) {
                result.setText("সঠিক সংখ্যা দিন");
            }
        });

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(numberInput);
        layout.addView(analyze);
        layout.addView(result);

        setContentView(layout);
    }
}
