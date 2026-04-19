/* 
 * Copyright (C) doublegsoft.net - All Rights Reserved
 *
 * Unauthorized copying of this file, via any medium is strictly prohibited.
 *
 * Proprietary and confidential
 */
package com.doublegsoft.jcommons.utils;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * TODO: ADD DESCRIPTION
 *
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 *
 * @since 1.0
 */
public class Safe {

  public static String safeString(Integer val) {
    if (val == null) {
      return null;
    }
    return val.toString();
  }

  public static String safeString(Long val) {
    if (val == null) {
      return null;
    }
    return val.toString();
  }

  public static String safeString(BigDecimal val) {
    if (val == null) {
      return null;
    }
    return val.toPlainString();
  }

  public static String safeString(Date val) {
    if (val == null) {
      return null;
    }
    return val.toString();
  }

  public static String safeString(Timestamp val) {
    if (val == null) {
      return null;
    }
    return val.toString();
  }

  public static Integer safeInteger(String val) {
    try {
      return Integer.valueOf(val);
    } catch (Exception ex) {
      return null;
    }
  }

  public static Integer safeInteger(Long val) {
    if (val == null) {
      return null;
    }
    return val.intValue();
  }

  public static Long safeLong(String val) {
    try {
      return Long.valueOf(val);
    } catch (Exception ex) {
      return null;
    }
  }

  public static Long safeLong(Integer val) {
    if (val == null) {
      return null;
    }
    return val.longValue();
  }

  public static BigDecimal safeBigDecimal(String val) {
    try {
      return new BigDecimal(val);
    } catch (Exception ex) {
      return null;
    }
  }

  public static Date safeDate(String val) {
    try {
      return Date.valueOf(val);
    } catch (Exception ex) {
      return null;
    }
  }

  public static Date safeDate(Long val) {
    if (val == null) {
      return null;
    }
    return new Date(val);
  }

  public static Timestamp safeTimestamp(String val) {
    try {
      return Timestamp.valueOf(val);
    } catch (Exception ex) {
      return null;
    }
  }

  public static Timestamp safeTimestamp(Long val) {
    if (val == null) {
      return null;
    }
    return new Timestamp(val);
  }

  public static <T> T safe(Object val, Class<T> clazz) {
    if (val == null) {
      return null;
    }
    if (val.getClass() == clazz) {
      return (T) val;
    }
    String str = val.toString();
    if (clazz == String.class) {
      if (str.trim().equals("")) {
        return (T) "";
      }
    }

    if (Strings.isBlank(str)) {
      return null;
    }
    if (clazz == String.class) {
      return (T) val;
    } else if (clazz == BigDecimal.class) {
      return (T) safeBigDecimal(str);
    } else if (clazz == Timestamp.class) {
      return (T) safeTimestamp(str);
    } else if (clazz == Date.class) {
      return (T) safeDate(str);
    } else if (clazz == Integer.class) {
      return (T) safeInteger(str);
    } else if (clazz == Long.class) {
      return (T) safeLong(str);
    }
    return (T) val;
  }

  public static <T> T safe(String val, Class<T> clazz) {
    if (val == null) {
      return null;
    }
    String str = val;
    if (Strings.isBlank(str)) {
      return null;
    }
    if (clazz == String.class) {
      return (T) val;
    } else if (clazz == BigDecimal.class) {
      return (T) safeBigDecimal(str);
    } else if (clazz == Timestamp.class) {
      return (T) safeTimestamp(str);
    } else if (clazz == Date.class) {
      return (T) safeDate(str);
    } else if (clazz == Integer.class) {
      return (T) safeInteger(str);
    } else if (clazz == Long.class) {
      return (T) safeLong(str);
    }
    return (T) val;
  }

  public static <T> List<T> safeMore(List<Object> vals, Class<T> clazz) {
    List<T> retVal = new ArrayList<T>();
    for (Object val : vals) {
      retVal.add((T)safe(val, clazz));
    }
    return retVal;
  }

  private Safe() {

  }

}
