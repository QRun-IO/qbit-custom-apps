/*
 * Copyright (c) 2021-2026 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.customapps.metadata;


import com.kingsrook.qbits.customapps.model.CustomAppBackendEnum;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.metadata.MetaDataProducerInterface;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.possiblevalues.QPossibleValueSource;


/*******************************************************************************
 **
 *******************************************************************************/
public class CustomAppBackendPossibleValueMetaDataProducer implements MetaDataProducerInterface<QPossibleValueSource>
{
   public static final String NAME = "customAppBackend";



   /*******************************************************************************
    **
    *******************************************************************************/
   @Override
   public QPossibleValueSource produce(QInstance qInstance) throws QException
   {
      return QPossibleValueSource.newForEnum(NAME, CustomAppBackendEnum.values());
   }

}
