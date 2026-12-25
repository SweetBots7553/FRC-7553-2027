from typing import Any

import cv2
from cv2 import VideoCapture
from numpy import dtype, floating, ndarray, integer
from objectdetection.cap_detector import CAPDetector

from pyapriltags import Detector, Detection


class AprilDetector(CAPDetector):

    def __init__(
        self,
        capture: VideoCapture,
        family: str,
        april_tag_width_meters: float,
        camera_params: tuple[float, float, float, float],
    ) -> None:

        self.april_width = april_tag_width_meters
        self.cam_params = camera_params

        self.detector = Detector(
            searchpath=["apriltags"],
            families=family,
            nthreads=1,
            quad_decimate=1.0,
            quad_sigma=0.0,
            refine_edges=1,
            decode_sharpening=0.25,
            debug=0,
        )

        super().__init__(capture)

    def _read_cap(self, frame: cv2.typing.MatLike):

        tags = self.detector.detect(
            cv2.cvtColor(frame, cv2.COLOR_BGR2GRAY), True, self.cam_params, 0
        )

        for t in tags:

            center = t.center.astype(int)

            cv2.polylines(
                frame,
                [t.corners.astype(int)],
                isClosed=True,
                color=(255, 0, 0),
                thickness=5,
            )

            cv2.putText(
                frame,
                f"{t.tag_id}",
                (center[0], center[1]),
                cv2.FONT_HERSHEY_SIMPLEX,
                1,
                (0, 255, 0),
                2,
            )

        cv2.imshow(f"{self.uuid}", frame)

    def get_json(self) -> str | None:
        pass
