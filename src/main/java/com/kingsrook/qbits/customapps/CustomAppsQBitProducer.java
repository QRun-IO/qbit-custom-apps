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

package com.kingsrook.qbits.customapps;


import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import com.kingsrook.qbits.customapps.definition.CustomAppsRegistry;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.logging.QLogger;
import com.kingsrook.qqq.backend.core.model.metadata.MetaDataProducerMultiOutput;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.qbits.QBitMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.qbits.QBitMetaDataProducer;


/*******************************************************************************
 **
 *******************************************************************************/
public class CustomAppsQBitProducer implements QBitMetaDataProducer<CustomAppsQBitConfig>
{
   private static final QLogger LOG = QLogger.getLogger(CustomAppsQBitProducer.class);

   private CustomAppsQBitConfig customAppsQBitConfig;



   /***************************************************************************
    **
    ***************************************************************************/
   @Override
   public QBitMetaData getQBitMetaData()
   {
      QBitMetaData qBitMetaData = new QBitMetaData()
         .withNamespace(getNamespace())
         .withConfig(getQBitConfig());

      /////////////////////////////////////////////////////////////////////////
      // look up details from properties file (which gets data from pom.xml) //
      /////////////////////////////////////////////////////////////////////////
      Properties properties = new Properties();
      try(InputStream in = getClass().getResourceAsStream("/qbit.properties"))
      {
         properties.load(in);
         qBitMetaData
            .withGroupId(properties.getProperty("qbit.groupId"))
            .withArtifactId(properties.getProperty("qbit.artifactId"))
            .withVersion(properties.getProperty("qbit.version"));
      }
      catch(IOException ioe)
      {
         LOG.error("Error reading qbit.properties", ioe);
      }

      return (qBitMetaData);
   }



   /***************************************************************************
    **
    ***************************************************************************/
   @Override
   public void postProduceActions(MetaDataProducerMultiOutput metaDataProducerMultiOutput, QInstance qInstance) throws QException
   {
      CustomAppsRegistry customAppsRegistry = metaDataProducerMultiOutput.get(CustomAppsRegistry.class, CustomAppsRegistry.NAME);
      qInstance.add(customAppsRegistry);
   }



   /*******************************************************************************
    ** Getter for qBitConfig
    *******************************************************************************/
   @Override
   public CustomAppsQBitConfig getQBitConfig()
   {
      return (this.customAppsQBitConfig);
   }



   /*******************************************************************************
    ** Setter for qBitConfig
    *******************************************************************************/
   public void setQBitConfig(CustomAppsQBitConfig customAppsQBitConfig)
   {
      this.customAppsQBitConfig = customAppsQBitConfig;
   }



   /*******************************************************************************
    ** Fluent setter for qBitConfig
    *******************************************************************************/
   public CustomAppsQBitProducer withQBitConfig(CustomAppsQBitConfig customAppsQBitConfig)
   {
      this.customAppsQBitConfig = customAppsQBitConfig;
      return (this);
   }

}
