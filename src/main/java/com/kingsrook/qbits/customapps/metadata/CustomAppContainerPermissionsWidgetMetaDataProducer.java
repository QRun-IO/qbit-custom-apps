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


import com.kingsrook.qbits.customapps.model.CustomAppContainer;
import com.kingsrook.qqq.backend.core.actions.dashboard.widgets.ChildRecordListRenderer;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.metadata.MetaDataProducer;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.dashboard.QWidgetMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.joins.JoinOn;
import com.kingsrook.qqq.backend.core.model.metadata.joins.JoinType;
import com.kingsrook.qqq.backend.core.model.metadata.joins.QJoinMetaData;


/*******************************************************************************
 ** The "users" section of a custom app container: the roles that hold the container's access
 ** permission (rows of the permission-to-role table), as a child record list.
 *******************************************************************************/
public class CustomAppContainerPermissionsWidgetMetaDataProducer extends MetaDataProducer<QWidgetMetaData>
{
   public static final String NAME      = "customAppContainerPermissions";
   public static final String JOIN_NAME = "customAppContainerRolePermission";



   /***************************************************************************
    ** The widget, and (as a side effect, once) its join.
    ***************************************************************************/
   @Override
   public QWidgetMetaData produce(QInstance qInstance) throws QException
   {
      if(qInstance.getJoin(JOIN_NAME) == null)
      {
         qInstance.addJoin(new QJoinMetaData()
            .withName(JOIN_NAME)
            .withLeftTable(CustomAppContainer.TABLE_NAME)
            .withRightTable("rolePermissionInt")
            .withType(JoinType.ONE_TO_MANY)
            .withJoinOn(new JoinOn("permissionId", "permissionId")));
      }
      QWidgetMetaData widget = ChildRecordListRenderer.widgetMetaDataBuilder(qInstance.getJoin(JOIN_NAME))
         .withLabel("Roles with access")
         .getWidgetMetaData();
      widget.setName(NAME);
      return (widget);
   }
}
