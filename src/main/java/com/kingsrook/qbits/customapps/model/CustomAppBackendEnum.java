/*
 * Copyright 2026 Kingsrook, LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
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
