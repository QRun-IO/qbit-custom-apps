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

package com.kingsrook.qbits.customapps.metadata;


import com.kingsrook.qqq.backend.core.actions.dashboard.widgets.AbstractWidgetRenderer;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.actions.widgets.RenderWidgetInput;
import com.kingsrook.qqq.backend.core.model.actions.widgets.RenderWidgetOutput;
import com.kingsrook.qqq.backend.core.model.dashboard.widgets.CompositeWidgetData;
import com.kingsrook.qqq.backend.core.model.dashboard.widgets.WidgetType;
import com.kingsrook.qqq.backend.core.model.dashboard.widgets.blocks.divider.DividerBlockData;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.metadata.MetaDataProducer;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.code.QCodeReference;
import com.kingsrook.qqq.backend.core.model.metadata.dashboard.QWidgetMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.fields.AdornmentType;
import com.kingsrook.qqq.backend.core.model.metadata.fields.FieldAdornment;
import com.kingsrook.qqq.backend.core.model.metadata.fields.QFieldMetaData;


/*******************************************************************************
 * Meta Data Producer for ViewScreenGenericCompositeWidget
 *
 * e.g., generic widget to be used on table virtual fields, to display a composite
 * block widget.
 *******************************************************************************/
public class CustomAppsGenericCompositeWidgetMetaDataProducer extends MetaDataProducer<QWidgetMetaData>
{
   public static final String NAME = "CustomAppsGenericCompositeWidget";



   /*******************************************************************************
    **
    *******************************************************************************/
   @Override
   public QWidgetMetaData produce(QInstance qInstance) throws QException
   {
      QWidgetMetaData genericCompositeBlockWidget = new QWidgetMetaData()
         .withName(NAME)
         .withType(WidgetType.COMPOSITE.getType())
         .withShowReloadButton(false)
         .withShowExportButton(false)
         .withIsCard(false)
         .withCodeReference(new QCodeReference(NoopWidgetRenderer.class));

      return genericCompositeBlockWidget;
   }



   /***************************************************************************
    *
    ***************************************************************************/
   public static <T extends QFieldMetaData> T applyToField(T field)
   {
      field.withFieldAdornment(new FieldAdornment(AdornmentType.WIDGET)
         .withValue(AdornmentType.WidgetValues.WIDGET_NAME, CustomAppsGenericCompositeWidgetMetaDataProducer.NAME));
      return (field);
   }



   /***************************************************************************
    * for a virtual field that is being used to draw a horizontal divider line,
    * set the appropriate widget-data value for the field in a record.
    ***************************************************************************/
   public static void setDividerValue(QRecord record, String fieldName)
   {
      CompositeWidgetData compositeWidgetData = new CompositeWidgetData()
         .withBlock(new DividerBlockData());
      record.setValue(fieldName, compositeWidgetData);
   }



   /***************************************************************************
    ** this widget - is not rendered in the traditional way, but rather,
    ** its data comes from the record's field, so noop to render here.
    ***************************************************************************/
   public static class NoopWidgetRenderer extends AbstractWidgetRenderer
   {
      /***************************************************************************
       **
       ***************************************************************************/
      @Override
      public RenderWidgetOutput render(RenderWidgetInput input) throws QException
      {
         return null;
      }
   }
}
