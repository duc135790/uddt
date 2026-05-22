package com.example.foodorderapp;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.text.NumberFormat;
import java.util.Locale;
public class FoodDetailActivity extends AppCompatActivity {
    private int quantity = 1;
    private MenuItemApi item;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_detail);

        item = new MenuItemApi(
                getIntent().getStringExtra("name"),
                getIntent().getDoubleExtra("price", 0),
                getIntent().getStringExtra("desc")
        );
        item.setId(getIntent().getIntExtra("id", 0));
        NumberFormat fmt = NumberFormat.getInstance(new Locale("vi", "VN"));
        TextView tvName  = findViewById(R.id.tv_detail_name);
        TextView tvPrice = findViewById(R.id.tv_detail_price);
        TextView tvDesc  = findViewById(R.id.tv_detail_desc);
        TextView tvQty   = findViewById(R.id.tv_quantity);
        ImageView ivFood = findViewById(R.id.iv_detail_food);
        Button btnMinus  = findViewById(R.id.btn_minus);
        Button btnPlus   = findViewById(R.id.btn_plus);
        EditText etNote  = findViewById(R.id.et_note);
        Button btnAdd    = findViewById(R.id.btn_add_to_cart);
        ImageButton btnBack = findViewById(R.id.btn_back);
        tvName.setText(item.getName());
        tvPrice.setText(fmt.format(item.getPrice()) + "đ");
        tvDesc.setText(item.getDescription());
        tvQty.setText(String.valueOf(quantity));

        String imageName = getIntent().getStringExtra("image_name");
        if (imageName != null && !imageName.isEmpty()) {
            int resId = getResources().getIdentifier(imageName, "drawable", getPackageName());
            if (resId != 0) ivFood.setImageResource(resId);
            else ivFood.setImageResource(R.drawable.food_default);
        } else {
            ivFood.setImageResource(R.drawable.food_default);
        }
        btnBack.setOnClickListener(v -> finish());
        btnMinus.setOnClickListener(v -> {
            if (quantity > 1) { quantity--; tvQty.setText(String.valueOf(quantity)); }
        });
        btnPlus.setOnClickListener(v -> {
            quantity++;
            tvQty.setText(String.valueOf(quantity));
        });

        btnAdd.setOnClickListener(v -> {
            CartItem ci = new CartItem();
            ci.setMenuItemApi(item);
            ci.setQuantity(quantity);
            ci.setNote(etNote.getText().toString().trim());
            CartManager.getInstance().addItem(ci);
            Toast.makeText(this, "Đã thêm " + item.getName() + " x" + quantity, Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}