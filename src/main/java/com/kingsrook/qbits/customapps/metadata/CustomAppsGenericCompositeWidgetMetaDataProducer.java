/*
 * Copyright (c) 2021-2026 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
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
