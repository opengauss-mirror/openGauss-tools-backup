/*
 * Copyright (c) 2026 Huawei Technologies Co., Ltd.
 * All rights reserved.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://opensource.org/licenses/MIT
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package jdbcgsbackup;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

abstract class DbBackupObject {

    protected final String name;
    protected final Schema schema;
    protected final String owner;

    protected DbBackupObject(String name, Schema schema, String owner) {
        this.name = name;
        this.schema = schema;
        this.owner = owner;
    }

    final String getName() {
        String regex = "^[0-9a-z_]{1,}$";
        Matcher ma = Pattern.compile(regex).matcher(name);
        if (ma.matches()) {
            return name;
        }
        return "\"" + name + "\"";
    }

    String getFullname() {
        return schema.getName() + "." + getName();
    }

    final String getOwner() {
        return owner;
    }

    String getSql(DataFilter dataFilter) {
        StringBuilder buf = new StringBuilder();
        appendCreateSql(buf, dataFilter);
        return buf.toString();
    }

    protected abstract StringBuilder appendCreateSql(StringBuilder buf);
    
    protected StringBuilder appendCreateSql(StringBuilder buf, DataFilter dataFilter) {
        return appendCreateSql(buf);
    }

}
