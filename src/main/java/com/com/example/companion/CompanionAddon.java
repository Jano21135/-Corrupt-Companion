package com.example.companion;

import com.example.companion.modules.Activity2Detector;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CompanionAddon extends MeteorAddon {
   public static final Logger LOG = LoggerFactory.getLogger(CompanionAddon.class);
   public static final Category CATEGORY = new Category("Corrupt+");

   public void onRegisterCategories() {
      Modules.registerCategory(CATEGORY);
   }

   public void onInitialize() {
      LOG.info("Initializing Corrupt Companion");
      Modules.get().add(new Activity2Detector());
   }

   public String getPackage() {
      return "com.example.companion";
   }
}
