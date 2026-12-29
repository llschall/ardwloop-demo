/*
 * Copyright 2024 Laurent Schall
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
package ardwloop.demo.model;

import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.llschall.ardwloop.serial.ArdwPortDescriptor;
import org.llschall.ardwloop.serial.DefaultPortSelector;
import org.llschall.ardwloop.serial.IArdwPortSelector;

import java.util.List;

public class CustomPortSelector implements IArdwPortSelector {

    final DefaultPortSelector delegate = new DefaultPortSelector();

    final String portName;

    public CustomPortSelector(String portName) {
        this.portName = portName;
    }

    @Override
    public boolean select(@NotNull ArdwPortDescriptor descriptor) {

        if(portName != null && ! portName.isEmpty()) {
            return portName.equals(descriptor.getSystemName());
        }
        return delegate.select(descriptor);
    }

    @NotNull
    @Override
    public List<ArdwPortDescriptor> list() {
        return delegate.list();
    }
}