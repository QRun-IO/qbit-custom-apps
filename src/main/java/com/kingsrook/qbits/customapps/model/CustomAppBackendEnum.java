/*
 * Copyright (c) 2021-2026 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.customapps.model;


import com.kingsrook.qqq.backend.core.model.metadata.possiblevalues.PossibleValueEnum;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingPossibleValueEnum;


/*******************************************************************************
 **
 *******************************************************************************/
@QMetaDataProducingPossibleValueEnum
public enum CustomAppBackendEnum implements PossibleValueEnum<Integer>
{
   LOOKER(1, "Looker"),
   URL(2, "URL"),
   LOCAL_WIDGET(3, "Local widget");

   private final Integer id;
   private final String  label;



   /*******************************************************************************
    **
    *******************************************************************************/
   CustomAppBackendEnum(Integer id, String label)
   {
      this.id = id;
      this.label = label;
   }



   /*******************************************************************************
    **
    *******************************************************************************/
   public static CustomAppBackendEnum getById(Integer id)
   {
      if(id == null)
      {
         return (null);
      }

      for(CustomAppBackendEnum value : CustomAppBackendEnum.values())
      {
         if(value.getId().equals(id))
         {
            return (value);
         }
      }

      return null;
   }



   /*******************************************************************************
    ** Getter for id
    **
    *******************************************************************************/
   public Integer getId()
   {
      return id;
   }



   /*******************************************************************************
    ** Getter for label
    **
    *******************************************************************************/
   public String getLabel()
   {
      return label;
   }



   /*******************************************************************************
    **
    *******************************************************************************/
   @Override
   public Integer getPossibleValueId()
   {
      return getId();
   }



   /*******************************************************************************
    **
    *******************************************************************************/
   @Override
   public String getPossibleValueLabel()
   {
      return getLabel();
   }
}
