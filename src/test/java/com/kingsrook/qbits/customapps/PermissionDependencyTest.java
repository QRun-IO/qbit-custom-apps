/*
 * Copyright (c) 2021-2026 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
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
