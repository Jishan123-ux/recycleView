package com.jishanit2.class_286;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.ads.nativetemplates.NativeTemplateStyle;
import com.google.android.ads.nativetemplates.TemplateView;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.material.button.MaterialButton;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
    RecyclerView recycleView;
    HashMap<String,String>hashMap;
    ArrayList<HashMap<String,String>>arrayList;
    ArrayList<HashMap<String,String>>finalArraylist;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recycleView=findViewById(R.id.recycleView);

        //=========iniatilize========
        MobileAds.initialize(this, initializationStatus -> {
        });




        mainItem();//==============item class on hashmap===========
        creatfinalItem();//==============item class on hashmap==========


        XAdapter xAdapter=new XAdapter();
        recycleView.setAdapter(xAdapter);
        recycleView.setLayoutManager(new LinearLayoutManager(MainActivity.this));

    }




    //=====adapter class for recycle view=======

    private  class  XAdapter extends  RecyclerView.Adapter{

        int BOOK_ITEM = 0;
        int VIDEO_ITEM = 1;    //getitemviewType class ti if..else calanor jonne duita int valu nibo
        int NATIVE_ADS_ITEM = 2;



        //======videoViewHolder---------
        private class videoViewHolder extends RecyclerView.ViewHolder{
            TextView videoText;
            ImageView videoImage;


            public videoViewHolder(@NonNull View itemView) {
                super(itemView);
                videoText=itemView.findViewById(R.id.videoText);
                videoImage=itemView.findViewById(R.id.videoImage);
            }
        }

        //===========bookViewHolder============
        private class bookViewHolder extends  RecyclerView.ViewHolder{
            ImageView bookImage;
            TextView bookTitle,bookAuthor;
            MaterialButton buttonGetbook;


            public bookViewHolder(@NonNull View itemView) {
                super(itemView);
                bookImage=itemView.findViewById(R.id.bookImage);
                bookTitle=itemView.findViewById(R.id.bookTitle);
                bookAuthor=itemView.findViewById(R.id.bookAuthor);
                buttonGetbook=itemView.findViewById(R.id.buttonGetbook);
            }
        }

        //=============nativeViewHolder============
        private  class nativeAdsViewHolder extends RecyclerView.ViewHolder{
            TemplateView templateView;

            public nativeAdsViewHolder(@NonNull View itemView) {
                super(itemView);
                templateView=itemView.findViewById(R.id.templateView);
            }
        }

        @NonNull
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater inflater=getLayoutInflater();  //onCreateview te layout inflate korlam

            if(viewType==BOOK_ITEM){
                View myView = inflater.inflate(R.layout.item_book,parent,false);
                return new bookViewHolder(myView);
            }
            else   if(viewType==NATIVE_ADS_ITEM){
                View myView = inflater.inflate(R.layout.item_nativeads,parent,false);
                return new nativeAdsViewHolder(myView);
            }
            else{
                View myView = inflater.inflate(R.layout.item_video,parent,false);
                return new videoViewHolder(myView);
            }


        }

        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

            if(getItemViewType(position)==BOOK_ITEM){
                bookViewHolder bHolder = (bookViewHolder) holder;

                hashMap=finalArraylist.get(position);
                String bookName = hashMap.get("bookName");
                String writerName = hashMap.get("writerName");
                String bookLink = hashMap.get("bookLink");
                String bookImage = hashMap.get("bookImage");

                bHolder.bookTitle.setText(bookName);
                bHolder.bookAuthor.setText(writerName);
                bHolder.buttonGetbook.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Toast.makeText(MainActivity.this,bookLink,Toast.LENGTH_SHORT).show();
                    }
                });
                Picasso.get().load(bookImage).into(bHolder.bookImage);


            }else if(getItemViewType(position)==VIDEO_ITEM){

                videoViewHolder vHolder = (videoViewHolder)holder;

                hashMap=finalArraylist.get(position);
                String videoTitle = hashMap.get("videoTitle");
                String videoId = hashMap.get("videoId");
                String imageUrl = "https://img.youtube.com/vi/"+videoId+"/0.jpg";
                vHolder.videoText.setText(videoTitle);
                Picasso.get().load(imageUrl).into(vHolder.videoImage);

            } else if (getItemViewType(position)==NATIVE_ADS_ITEM){
                nativeAdsViewHolder nHolder =(nativeAdsViewHolder)holder;


                AdLoader adLoader = new AdLoader.Builder(MainActivity.this, "ca-app-pub-3940256099942544/2247696110")
                        .forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
                            @Override
                            public void onNativeAdLoaded(NativeAd nativeAd) {
                                nHolder.templateView.setNativeAd(nativeAd);
                            }
                        })
                        .build();

                adLoader.loadAd(new AdRequest.Builder().build());
            }
        }

        @Override
        public int getItemCount() {
            return finalArraylist.size();   //aikane get item count er jayga arraylist.size dibo
        }

        @Override
        public int getItemViewType(int position) {
            hashMap=finalArraylist.get(position);
            String itemType = hashMap.get("itemType"); //string diye item type ber kore nilam
            if (itemType.contains("BOOK")) return BOOK_ITEM;
            else if (itemType.contains("NATIVE_ADS")) return NATIVE_ADS_ITEM;
            else return VIDEO_ITEM;

        }
    }
    //=============hashmap item=========
    private void mainItem (){
        arrayList=new ArrayList<>();

        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);



        //=====item for video=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","VIDEO");
        hashMap.put("videoTitle","Kobita James | Kobita Tumi Shopnocharini hoiye ( কবিতা তুমি ) Lyrics - James");
        hashMap.put("videoId","wnfUpOch510");
        arrayList.add(hashMap);

        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);



        //=====item for video=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","VIDEO");
        hashMap.put("videoTitle","Kobita James | Kobita Tumi Shopnocharini hoiye ( কবিতা তুমি ) Lyrics - James");
        hashMap.put("videoId","wnfUpOch510");
        arrayList.add(hashMap);

        //=====item for video=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","VIDEO");
        hashMap.put("videoTitle","Kobita James | Kobita Tumi Shopnocharini hoiye ( কবিতা তুমি ) Lyrics - James");
        hashMap.put("videoId","wnfUpOch510");
        arrayList.add(hashMap);
        //=====item for video=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","VIDEO");
        hashMap.put("videoTitle","Kobita James | Kobita Tumi Shopnocharini hoiye ( কবিতা তুমি ) Lyrics - James");
        hashMap.put("videoId","wnfUpOch510");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);
        //=====item for book=========
        hashMap=new HashMap<>();
        hashMap.put("itemType","BOOK");
        hashMap.put("bookName","কোথাও কেউ নেই (হার্ডকভার)");
        hashMap.put("writerName","হুমায়ূন আহমেদ");
        hashMap.put("bookLink","https://www.rokomari.com/book/1241/kothao-kew-nei");
        hashMap.put("bookImage","https://rokbucket.rokomari.io/ProductNew20190903/260X372/Kothao_Kew_Nei-Humayun_Ahmed-f86bd-1241.jpg");
        arrayList.add(hashMap);


    }
    //============final hashmap item==========
    private void creatfinalItem() {
        finalArraylist = new ArrayList<>();


        for (int x = 0; x < arrayList.size(); x++) {

            if (x > 1 && x % 3 == 0) {
                hashMap = new HashMap<>();
                hashMap.put("itemType", "NATIVE_ADS");
                finalArraylist.add(hashMap);
            }

            hashMap = arrayList.get(x);
            finalArraylist.add(hashMap);
        }

    }

}