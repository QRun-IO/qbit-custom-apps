/*
 * Copyright (c) 2021-2026 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.customapps.metadata;


import com.kingsrook.qbits.customapps.definition.CustomAppsRegistry;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.metadata.MetaDataProducer;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;


/*******************************************************************************
 ** Meta Data Producer for CustomAppsRegistryMetaDataProducer
 *******************************************************************************/
public class CustomAppsRegistryMetaDataProducer extends MetaDataProducer<CustomAppsRegistry>
{

   /*******************************************************************************
    **
    *******************************************************************************/
   @Override
   public CustomAppsRegistry produce(QInstance qInstance) throws QException
   {
      return (new CustomAppsRegistry());
   }

}
