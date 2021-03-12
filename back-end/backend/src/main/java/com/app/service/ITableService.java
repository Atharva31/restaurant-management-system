package com.app.service;

import java.util.List;

import com.app.dto.TableDTO;
import com.app.pojos.RestaurantTable;

public interface ITableService {

	public List<RestaurantTable> getTableList();

	public  String addTableDetails(TableDTO table);

	public String bookTable(TableDTO table);
}
