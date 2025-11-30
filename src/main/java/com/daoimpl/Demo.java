package com.daoimpl;


import java.time.LocalDateTime;

import com.bitebox.model.Menu;

import com.bitebox.model.User;

public class Demo {
  
	public static void main(String[] args) {
	 MenuDaoImp dao= new MenuDaoImp();
	  
	 
     dao.addMenu(new Menu(16,
         "Crunchy Taco",
         99,
         "Crispy corn shell filled with seasoned beef, lettuce, and cheese",
         "crunchy_taco.jpg",
         true,
         12,
         4.3
     ));

     dao.addMenu(new Menu(17,
         "Soft Chicken Taco",
         129,
         "Soft flour tortilla with grilled chicken and creamy sauce",
         "taco chi.webp",
         true,
         12,
         4.4
     ));

     dao.addMenu(new Menu(18,
         "Bean Burrito",
         149,
         "Refried beans, cheese, and red sauce wrapped in a soft tortilla",
         "vegetable-burrito-10-scaled.webp",
         true,
         12,
         4.2
     ));

     dao.addMenu(new Menu(19,
         "Cheesy Gordita Crunch",
         179,
         "Soft flatbread wrapped around a crunchy taco with melted cheese",
         "groita.avif",
         true,
         12,
         4.6
     ));

     dao.addMenu(new Menu(20,
         "Nachos BellGrande",
         199,
         "Crispy nachos topped with chicken, cheese sauce, beans, and sour cream",
         "taco-bell-grande-nachos.jpg",
         true,
         12,
         4.5
     ));

     dao.addMenu(new Menu(21,
         "Quesadilla",
         179,
         "Grilled tortilla stuffed with melted cheese and chicken",
         "quesadilla.jpg",
         true,
         12,
         4.4
     ));

     dao.addMenu(new Menu(22,
         "Chilaquilis",
         229,
         " a traditional Mexican breakfast dish",
         "Chilaquiles_EXPS_FT24_276331_0416_JR_08.jpg",
         true,
         12,
         4.7
     ));

     dao.addMenu(new Menu(23,
         "Cinnamon Twists",
         89,
         "Crispy, sweet cinnamon-sugar twists — perfect dessert!",
         "cinna.jpeg",
         true,
         12,
         4.3
     ));

     System.out.println("✅ All Taco Bell menu items inserted successfully!");
	}
}
