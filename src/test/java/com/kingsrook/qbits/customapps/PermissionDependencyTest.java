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
