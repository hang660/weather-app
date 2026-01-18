package com.coolweather.android.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

/**
 * 天气数据库操作管理类
 */
public class WeatherDatabaseManager {
    
    private static WeatherDatabaseManager instance;
    private WeatherDatabaseHelper dbHelper;
    private SQLiteDatabase database;
    
    private WeatherDatabaseManager(Context context) {
        dbHelper = new WeatherDatabaseHelper(context);
        database = dbHelper.getWritableDatabase();
    }
    
    /**
     * 获取单例实例
     */
    public static synchronized WeatherDatabaseManager getInstance(Context context) {
        if (instance == null) {
            instance = new WeatherDatabaseManager(context.getApplicationContext());
        }
        return instance;
    }
    
    /**
     * 关闭数据库
     */
    public void closeDatabase() {
        if (database != null && database.isOpen()) {
            database.close();
        }
    }
    
    /**
     * 保存省份数据
     */
    public boolean saveProvince(Province province) {
        ContentValues values = new ContentValues();
        values.put("province_name", province.getProvinceName());
        values.put("province_code", province.getProvinceCode());
        long result = database.insert("Province", null, values);
        return result != -1;
    }
    
    /**
     * 保存城市数据
     */
    public boolean saveCity(City city) {
        ContentValues values = new ContentValues();
        values.put("city_name", city.getCityName());
        values.put("city_code", city.getCityCode());
        values.put("province_id", city.getProvinceId());
        long result = database.insert("City", null, values);
        return result != -1;
    }
    
    /**
     * 保存县数据
     */
    public boolean saveCounty(County county) {
        ContentValues values = new ContentValues();
        values.put("county_name", county.getCountyName());
        values.put("weather_id", county.getWeatherId());
        values.put("city_id", county.getCityId());
        long result = database.insert("County", null, values);
        return result != -1;
    }
    
    /**
     * 加载所有省份数据
     */
    public List<Province> loadProvinces() {
        List<Province> provinceList = new ArrayList<>();
        Cursor cursor = database.query("Province", null, null, null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                Province province = new Province();
                province.setId(cursor.getInt(cursor.getColumnIndex("id")));
                province.setProvinceName(cursor.getString(cursor.getColumnIndex("province_name")));
                province.setProvinceCode(cursor.getInt(cursor.getColumnIndex("province_code")));
                provinceList.add(province);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return provinceList;
    }
    
    /**
     * 加载指定省份下的所有城市
     */
    public List<City> loadCities(int provinceId) {
        List<City> cityList = new ArrayList<>();
        Cursor cursor = database.query("City", null, "province_id = ?", 
                new String[] { String.valueOf(provinceId) }, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                City city = new City();
                city.setId(cursor.getInt(cursor.getColumnIndex("id")));
                city.setCityName(cursor.getString(cursor.getColumnIndex("city_name")));
                city.setCityCode(cursor.getInt(cursor.getColumnIndex("city_code")));
                city.setProvinceId(provinceId);
                cityList.add(city);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return cityList;
    }
    
    /**
     * 加载指定城市下的所有县
     */
    public List<County> loadCounties(int cityId) {
        List<County> countyList = new ArrayList<>();
        Cursor cursor = database.query("County", null, "city_id = ?", 
                new String[] { String.valueOf(cityId) }, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                County county = new County();
                county.setId(cursor.getInt(cursor.getColumnIndex("id")));
                county.setCountyName(cursor.getString(cursor.getColumnIndex("county_name")));
                county.setWeatherId(cursor.getString(cursor.getColumnIndex("weather_id")));
                county.setCityId(cityId);
                countyList.add(county);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return countyList;
    }
} 