/*
 * Copyright (c) 2021-2026 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.customapps;


import java.util.List;
import com.kingsrook.qqq.api.model.metadata.ApiInstanceMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.producers.MetaDataCustomizerInterface;
import com.kingsrook.qqq.backend.core.model.metadata.qbits.QBitConfig;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData;
import com.kingsrook.qqq.backend.core.utils.ClassPathUtils;


/*******************************************************************************
 ** Configuration data for this qbit.
 **
 *******************************************************************************/
public class CustomAppsQBitConfig implements QBitConfig
{
   private MetaDataCustomizerInterface<QTableMetaData> tableMetaDataCustomizer;

   private static boolean apiMiddlewareModuleAvailable;

   private boolean includeApiVersions = false;
   private String  componentSourceUrl;

   private String backendName;

   private java.util.Set<String> allowedComponentHosts = new java.util.LinkedHashSet<>();



   /*******************************************************************************
    ** Constructor
    **
    *******************************************************************************/
   public CustomAppsQBitConfig()
   {
      apiMiddlewareModuleAvailable = ClassPathUtils.isClassAvailable(ApiInstanceMetaData.class.getName());
   }



   /***************************************************************************
    **
    ***************************************************************************/
   @Override
   public void validate(QInstance qInstance, List<String> errors)
   {
      assertCondition(backendName != null && !backendName.isBlank(), "backendName is required for the Custom Apps QBit", errors);
      if(includeApiVersions && !apiMiddlewareModuleAvailable)
      {
         errors.add("Custom Apps QBit is configured to includeApiVersions, but the qqq-middleware-api module is available.");
      }
   }



   /*******************************************************************************
    ** Getter for tableMetaDataCustomizer
    *******************************************************************************/
   public MetaDataCustomizerInterface<QTableMetaData> getTableMetaDataCustomizer()
   {
      return (this.tableMetaDataCustomizer);
   }



   /*******************************************************************************
    ** Setter for tableMetaDataCustomizer
    *******************************************************************************/
   public void setTableMetaDataCustomizer(MetaDataCustomizerInterface<QTableMetaData> tableMetaDataCustomizer)
   {
      this.tableMetaDataCustomizer = tableMetaDataCustomizer;
   }



   /*******************************************************************************
    ** Fluent setter for tableMetaDataCustomizer
    *******************************************************************************/
   public CustomAppsQBitConfig withTableMetaDataCustomizer(MetaDataCustomizerInterface<QTableMetaData> tableMetaDataCustomizer)
   {
      this.tableMetaDataCustomizer = tableMetaDataCustomizer;
      return (this);
   }



   /*******************************************************************************
    ** Getter for includeApiVersions
    *******************************************************************************/
   public boolean getIncludeApiVersions()
   {
      return (this.includeApiVersions);
   }



   /*******************************************************************************
    ** Setter for includeApiVersions
    *******************************************************************************/
   public void setIncludeApiVersions(boolean includeApiVersions)
   {
      this.includeApiVersions = includeApiVersions;
   }



   /*******************************************************************************
    ** Fluent setter for includeApiVersions
    *******************************************************************************/
   public CustomAppsQBitConfig withIncludeApiVersions(boolean includeApiVersions)
   {
      this.includeApiVersions = includeApiVersions;
      return (this);
   }



   /*******************************************************************************
    ** Getter for apiMiddlewareModuleAvailable
    **
    *******************************************************************************/
   public static boolean getApiMiddlewareModuleAvailable()
   {
      return apiMiddlewareModuleAvailable;
   }



   /*******************************************************************************
    ** Getter for componentSourceUrl
    *******************************************************************************/
   public String getComponentSourceUrl()
   {
      return (this.componentSourceUrl);
   }



   /*******************************************************************************
    ** Setter for componentSourceUrl
    *******************************************************************************/
   public void setComponentSourceUrl(String componentSourceUrl)
   {
      this.componentSourceUrl = componentSourceUrl;
   }



   /*******************************************************************************
    ** Fluent setter for componentSourceUrl
    *******************************************************************************/
   public CustomAppsQBitConfig withComponentSourceUrl(String componentSourceUrl)
   {
      this.componentSourceUrl = componentSourceUrl;
      return (this);
   }



   /*******************************************************************************
    ** The backend the qbit's tables live on.
    *******************************************************************************/
   @Override
   public String getDefaultBackendNameForTables()
   {
      return (backendName);
   }



   /*******************************************************************************
    ** Getter for backendName
    *******************************************************************************/
   public String getBackendName()
   {
      return (this.backendName);
   }



   /*******************************************************************************
    ** Fluent setter for backendName
    *******************************************************************************/
   public CustomAppsQBitConfig withBackendName(String backendName)
   {
      this.backendName = backendName;
      return (this);
   }



   /*******************************************************************************
    ** Getter for allowedComponentHosts (lower-case host names an https component
    ** bundle may be loaded from; empty means paths on this application only)
    *******************************************************************************/
   public java.util.Set<String> getAllowedComponentHosts()
   {
      return (this.allowedComponentHosts);
   }



   /*******************************************************************************
    ** Fluent setter for allowedComponentHosts
    *******************************************************************************/
   public CustomAppsQBitConfig withAllowedComponentHosts(java.util.Collection<String> hosts)
   {
      this.allowedComponentHosts = new java.util.LinkedHashSet<>();
      hosts.forEach(host -> this.allowedComponentHosts.add(host.toLowerCase()));
      return (this);
   }

}
