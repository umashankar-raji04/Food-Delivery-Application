<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Order Confirmation</title>
  <style>
    body {
      margin: 0;
      min-height: 100vh;
      background: #fff;
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      font-family: 'Segoe UI', 'Arial', sans-serif;
      overflow-x: hidden;
    }

    .center-box {
      display: flex;
      flex-direction: column;
      align-items: center;
      margin-top: 60px;
    }

    /* Spinner and checkmark animation */
    .checkmark-container {
      position: relative;
      width: 120px;
      height: 120px;
      margin-bottom: 24px;
    }

    .spinner {
      width: 120px;
      height: 120px;
      border: 8px solid #e0fbe0;
      border-top: 8px solid #2ecc40;
      border-radius: 50%;
      animation: spin 1.2s cubic-bezier(.68,-0.55,.27,1.55) forwards;
      position: absolute;
      top: 0; left: 0;
      z-index: 1;
    }

    @keyframes spin {
      0% { transform: rotate(0deg);}
      80% { transform: rotate(360deg);}
      100% { transform: rotate(360deg); opacity: 0;}
    }

    .checkmark {
      width: 120px;
      height: 120px;
      position: absolute;
      top: 0; left: 0;
      z-index: 2;
      display: flex;
      align-items: center;
      justify-content: center;
      opacity: 0;
      animation: showCheck 1.2s 1.1s forwards;
    }

    @keyframes showCheck {
      0% { opacity: 0; }
      100% { opacity: 1; }
    }

    .checkmark svg {
      width: 80px;
      height: 80px;
      stroke: #2ecc40;
      stroke-width: 7;
      stroke-linecap: round;
      stroke-linejoin: round;
      fill: none;
      stroke-dasharray: 100;
      stroke-dashoffset: 100;
      animation: drawCheck 0.7s 1.2s forwards;
    }

    @keyframes drawCheck {
      to { stroke-dashoffset: 0; }
    }

    .success-text {
      color: #2ecc40;
      font-size: 2rem;
      font-weight: bold;
      margin-top: 18px;
      margin-bottom: 40px;
      text-align: center;
      letter-spacing: 1px;
      text-shadow: 0 2px 8px #e0fbe0;
    }

    /* Delivery boy animation */
    .delivery-anim {
      position: fixed;
      left: -180px;
      bottom: 60px;
      z-index: 10;
      width: 160px;
      height: 100px;
      pointer-events: none;
      animation: deliveryMove 2.8s 1.7s cubic-bezier(.68,-0.55,.27,1.55) forwards;
    }

    @keyframes deliveryMove {
      0% { left: -180px; }
      100% { left: 100vw; }
    }

    /* Responsive */
    @media (max-width: 600px) {
      .checkmark-container { width: 80px; height: 80px; }
      .spinner, .checkmark { width: 80px; height: 80px; }
      .checkmark svg { width: 54px; height: 54px; }
      .delivery-anim { width: 100px; height: 60px; bottom: 24px; }
      .success-text { font-size: 1.2rem; }
    }
  </style>
  <script>
    setTimeout(function() {
      window.location.href = "callRestaurantServlet";
    }, 5000);
  </script>
</head>
<body>
  <div class="center-box">
    <div class="checkmark-container">
      <div class="spinner"></div>
      <div class="checkmark">
        <svg viewBox="0 0 52 52">
          <polyline points="14,28 23,37 38,17"/>
        </svg>
      </div>
    </div>
    <div class="success-text">Order Successfully Placed</div>
  </div>
  <!-- Delivery boy on scooter SVG animation -->
  <div class="delivery-anim">
    <svg viewBox="0 0 160 100">
      <!-- Scooter body -->
      <ellipse cx="60" cy="80" rx="32" ry="12" fill="#222" opacity="0.18"/>
      <rect x="40" y="60" width="60" height="18" rx="8" fill="#ff4d1a"/>
      <rect x="90" y="70" width="30" height="10" rx="5" fill="#a259e6"/>
      <!-- Wheels -->
      <circle cx="50" cy="88" r="10" fill="#222"/>
      <circle cx="110" cy="88" r="10" fill="#222"/>
      <circle cx="50" cy="88" r="6" fill="#fff"/>
      <circle cx="110" cy="88" r="6" fill="#fff"/>
      <!-- Delivery box -->
      <rect x="110" y="50" width="22" height="18" rx="4" fill="#4b2067" stroke="#fff" stroke-width="2"/>
      <!-- Boy body -->
      <ellipse cx="70" cy="60" rx="10" ry="16" fill="#ffe0b3"/>
      <rect x="65" y="40" width="10" height="20" rx="5" fill="#a259e6"/>
      <!-- Head -->
      <circle cx="70" cy="36" r="10" fill="#ffe0b3" stroke="#222" stroke-width="1"/>
      <!-- Helmet -->
      <path d="M60 36 Q70 20 80 36" fill="#ff4d1a" stroke="#222" stroke-width="1"/>
      <!-- Arm -->
      <rect x="75" y="50" width="16" height="5" rx="2.5" fill="#ffe0b3" transform="rotate(20 75 50)"/>
      <!-- Handlebar -->
      <rect x="120" y="75" width="18" height="3" rx="1.5" fill="#222"/>
      <!-- Smile -->
      <path d="M66 40 Q70 44 74 40" stroke="#222" stroke-width="1.5" fill="none"/>
    </svg>
  </div>
</body>
</html>