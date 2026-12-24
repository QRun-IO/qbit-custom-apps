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

package com.kingsrook.qbits.customapps.widgets;


import java.util.Map;
import com.kingsrook.qqq.backend.core.actions.dashboard.widgets.AbstractWidgetRenderer;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.exceptions.QUserFacingException;
import com.kingsrook.qqq.backend.core.model.actions.widgets.RenderWidgetInput;
import com.kingsrook.qqq.backend.core.model.actions.widgets.RenderWidgetOutput;
import com.kingsrook.qqq.backend.core.model.dashboard.widgets.QWidgetData;
import com.kingsrook.qqq.backend.core.model.dashboard.widgets.WidgetType;


/*******************************************************************************
 **
 *******************************************************************************/
public class LookerWidgetRenderer extends AbstractWidgetRenderer
{
   /*******************************************************************************
    **
    *******************************************************************************/
   @Override
   public RenderWidgetOutput render(RenderWidgetInput input) throws QException
   {
      try
      {
         Map<String, String> queryParams = input.getQueryParams();
         if(!queryParams.containsKey("dashboardId") || queryParams.get("dashboardId") == null)
         {
            throw (new QUserFacingException("LookerWidgetRenderer requires a dashboardId to be provided."));
         }

         int dashboardId = Integer.parseInt(queryParams.get("dashboardId"));
         return (new RenderWidgetOutput(new LookerWidgetData().withDashboardId(dashboardId)));
      }
      catch(QException qe)
      {
         throw (qe);
      }
      catch(Exception e)
      {
         throw (new QException("Error rendering LookerWidget", e));
      }
   }



   /***************************************************************************
    **
    ***************************************************************************/
   public static class LookerWidgetData extends QWidgetData
   {
      private Integer dashboardId;



      /***************************************************************************
       **
       ***************************************************************************/
      @Override
      public String getType()
      {
         return WidgetType.CUSTOM_COMPONENT.getType();
      }



      /*******************************************************************************
       ** Getter for dashboardId
       *******************************************************************************/
      public Integer getDashboardId()
      {
         return (this.dashboardId);
      }



      /*******************************************************************************
       ** Setter for dashboardId
       *******************************************************************************/
      public void setDashboardId(Integer dashboardId)
      {
         this.dashboardId = dashboardId;
      }



      /*******************************************************************************
       ** Fluent setter for dashboardId
       *******************************************************************************/
      public LookerWidgetData withDashboardId(Integer dashboardId)
      {
         this.dashboardId = dashboardId;
         return (this);
      }
   }

}
