/*
 * Copyright (c) 2021-2025 Kingsrook, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

/*
 * QQQ - Low-code Application Framework for Engineers.
 * Copyright (C) 2021-2025.  Kingsrook, LLC
 * 651 N Broad St Ste 205 # 6917 | Middletown DE 19709 | United States
 * contact@kingsrook.com
 * https://github.com/Kingsrook/
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.kingsrook.qbits.customapps;


import com.tngtech.archunit.core.importer.ClassFileImporter;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


/*******************************************************************************
 ** Keep the existing permission helper compatible without allowing new model dependencies.
 *******************************************************************************/
class PermissionDependencyTest
{
   /*******************************************************************************
    ** Only the permission entity and its object type are part of this integration.
    *******************************************************************************/
   @Test
   void restrictPermissionModelReferences()
   {
      String model = "com.kingsrook.qbits.userrolepermissions.model.";
      var classes = new ClassFileImporter().importUrl(CustomAppsQBitProducer.class.getProtectionDomain().getCodeSource().getLocation());
      var referenced = classes.stream()
         .flatMap(type -> type.getDirectDependenciesFromSelf().stream())
         .map(dependency -> dependency.getTargetClass().getName())
         .filter(name -> name.startsWith(model))
         .distinct().toList();
      assertThat(referenced).isSubsetOf(model + "Permission", model + "PermissionObjectType");
   }
}
