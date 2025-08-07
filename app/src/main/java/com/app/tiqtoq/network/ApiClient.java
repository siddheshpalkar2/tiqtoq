package com.app.tiqtoq.network;


import com.google.gson.Strictness;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;


public class ApiClient {
    private static ApiClient sharedInstance = new ApiClient();
    private ApiInterface apiService;
    public Enums.UrlType urlType = Enums.UrlType.API;
    public String otherUrl = "";

    public ApiInterface getApiService() {
        apiService = getClient().create(ApiInterface.class);
        return apiService;
    }

    /**
     * Private singleton constructor.
     */
/*
    private ApiClient() {
        apiService = getClient().create(ApiInterface.class);
    }
*/
    public static ApiClient getInstance() {
  /*      try {
            if (sharedInstance == null) {
                sharedInstance = new ApiClient();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }*/
        return sharedInstance;
    }


    public void reset() {
        urlType = Enums.UrlType.API;
    }


    public void setRefreshTokenClient() {
        reset();
        urlType = Enums.UrlType.REFRESH_TOKEN;
    }

    public void setServerClient(Enums.UrlType setUrlType) {
        urlType = setUrlType;
    }


    public Retrofit getClient() {

        String path = "";

        switch (urlType) {


            case API:  // http://www.chillybuz.com/api/
                path = Constants.APIMAIN_URL;
                break;
        }

        return new Retrofit.Builder()
                .baseUrl(path)
                .addConverterFactory(GsonConverterFactory.create())
                .addConverterFactory(ScalarsConverterFactory.create())
                .client(createClient())
                // .client(trustCert(context))
                .build();
    }

    public OkHttpClient createClient() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
            httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
//            httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.NONE);

        OkHttpClient.Builder clientBuilder = new OkHttpClient.Builder();
        clientBuilder.addInterceptor(httpLoggingInterceptor);
        // clientBuilder.addInterceptor(networkInterceptor); // Add your network interceptor here
        clientBuilder.connectTimeout(30, TimeUnit.SECONDS);
        clientBuilder.readTimeout(30, TimeUnit.SECONDS);
        clientBuilder.retryOnConnectionFailure(true);

        // return configureClient(clientBuilder);
        // If configureClient just builds the client, you can do:
        return clientBuilder.build();
    }
}
