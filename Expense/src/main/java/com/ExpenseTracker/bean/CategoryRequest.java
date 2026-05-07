package com.ExpenseTracker.bean;



import com.ExpenseTracker.entity.CategoryType;
import lombok.Data;

@Data
public class CategoryRequest {

	private String name;
	private String icon;
	private String color;
	
	private CategoryType type;
	
}
