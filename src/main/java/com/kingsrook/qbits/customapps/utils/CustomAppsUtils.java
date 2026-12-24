/*
 * Copyright (c) 2021-2026 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.customapps.utils;


import java.util.List;
import java.util.Optional;
import com.kingsrook.qbits.customapps.model.CustomApp;
import com.kingsrook.qbits.customapps.model.CustomAppContainer;
import com.kingsrook.qbits.customapps.model.CustomAppIcon;
import com.kingsrook.qbits.customapps.model.CustomAppSection;
import com.kingsrook.qqq.backend.core.actions.tables.QueryAction;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QFilterOrderBy;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QQueryFilter;
import com.kingsrook.qqq.backend.core.model.metadata.fields.AdornmentType;
import com.kingsrook.qqq.backend.core.model.metadata.fields.FieldAdornment;
import com.kingsrook.qqq.backend.core.model.metadata.frontend.QFrontendFieldMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.frontend.QFrontendTableMetaData;
import com.kingsrook.qqq.backend.core.utils.StringUtils;
import static com.kingsrook.qqq.backend.core.model.metadata.fields.AdornmentType.ChipValues.iconAndColorValues;


/*******************************************************************************
 **
 *******************************************************************************/
public class CustomAppsUtils
{
   /***************************************************************************
    **
    ***************************************************************************/
   public static void addDynamicIconChipAdornments(QFrontendTableMetaData table, String fieldName) throws QException
   {
      QFrontendFieldMetaData   field            = table.getFields().get(fieldName);
      Optional<FieldAdornment> chipAdornmentOpt = field.getAdornments().stream().filter(a -> a.getType().equals(AdornmentType.CHIP)).findFirst();
      if(chipAdornmentOpt.isPresent())
      {
         ////////////////////////////////////////////////////////////
         // look up all icons in the system and add chips for them //
         ////////////////////////////////////////////////////////////
         List<CustomAppIcon> customAppIcons = QueryAction.execute(CustomAppIcon.TABLE_NAME, CustomAppIcon.class, new QQueryFilter().withOrderBy(new QFilterOrderBy("name")));
         for(CustomAppIcon icon : customAppIcons)
         {
            chipAdornmentOpt.get().withValues(iconAndColorValues(icon.getId(), icon.getIconId(), AdornmentType.ChipValues.COLOR_SECONDARY));
         }
      }
   }



   /***************************************************************************
    **
    ***************************************************************************/
   public static String getCamelCaseName(String name, String tableName)
   {
      name = nameToCamelCase(name);
      switch(tableName)
      {
         case CustomApp.TABLE_NAME -> name = "qca" + StringUtils.ucFirst(name);
         case CustomAppSection.TABLE_NAME -> name = "qcas" + StringUtils.ucFirst(name);
         case CustomAppContainer.TABLE_NAME -> name = "qcac" + StringUtils.ucFirst(name);
         default ->
         {
            ////////////////////////////////////////////////////////////
            // dont add a prefix in this case and lowercase the start //
            ////////////////////////////////////////////////////////////
            name = StringUtils.lcFirst(name);
         }
      }

      return (name);
   }



   /*******************************************************************************
    ** transform an app name into a camelCase name
    *******************************************************************************/
   private static String nameToCamelCase(String label)
   {
      String[] parts = label
         .replaceAll("[^a-zA-Z0-9]+", " ")
         .trim()
         .split("\\s+");

      StringBuilder result = new StringBuilder(parts[0].toLowerCase());

      for(int i = 1; i < parts.length; i++)
      {
         result.append(parts[i].substring(0, 1).toUpperCase()).append(parts[i].substring(1).toLowerCase());
      }

      return result.toString();
   }
}
