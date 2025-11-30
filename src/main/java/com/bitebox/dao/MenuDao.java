package com.bitebox.dao;

import java.util.List;

import com.bitebox.model.Menu;

public interface MenuDao {
	 void addMenu(Menu menu);
	    Menu getMenu(int menuId);
	    void updateMenu(Menu menu);
	    void deleteMenu(int menuId);
	    List<Menu> getAllMenus();
	    List<Menu> getMenuByRestaurantId(int restaurant);
	    public List<Menu> searchMenu(String keyword);
}
